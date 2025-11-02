/* newOtp.js — portal-side OTP helpers for plumber verification */
(function (global, $) {
  "use strict";

  // -------------------- helpers --------------------
  function getFormFrom(btn) {
    return (typeof findClosestElementId === "function")
      ? "#" + findClosestElementId(btn, "form")
      : "#" + $(btn).closest("form").attr("id");
  }

  function getRegisteredFlag() {
    // radio created by Spring: name="reqDTO.isULBRegisterd"
    var v = $('input[name="reqDTO.isULBRegisterd"]:checked').val();
    // default to 'Y' so server-side guard still evaluates
    return v ? v : "Y";
  }

  function getPlumberId() {
    return $("#plumberName").val();
  }

  function ajaxPost(url, payload, btn) {
    // Prefer project’s unified ajax if present
    if (typeof __doAjaxRequestForSave === "function") {
      return __doAjaxRequestForSave(url, "post", payload, false, "", btn);
    }
    // Fallback: synchronous-ish jQuery post (returns plain object or null)
    var out = null;
    $.ajax({
      url: url,
      type: "POST",
      data: payload,
      async: false,
      dataType: "json",
      success: function (r) { out = r; },
      error:   function () { out = null; }
    });
    return out;
  }

  function normResp(res, okMsg, failMsg) {
    var ok = (res && (res.ok === true || res.status === true || res.success === true));
    return {
      ok: ok,
      msg: (res && (res.msg || res.message)) ? (res.msg || res.message) : (ok ? okMsg : failMsg)
    };
  }

  function note(type, msg, fallback) {
    var fns = {
      info:    global.showInfomsgboxTitle,
      success: global.showSuccessmsgboxTitle,
      error:   global.showErrormsgboxTitle
    };
    if (typeof fns[type] === "function") fns[type](msg);
    else alert(fallback || msg);
  }

  // Prevent double-clicks while a click handler runs
  function withBusy(btn, fn) {
    var $b = $(btn);
    if ($b.prop("disabled")) return;
    $b.prop("disabled", true);
    try { fn(); }
    finally { setTimeout(function(){ $b.prop("disabled", false); }, 300); }
  }

  // Disable Proceed when PRIVATE and OTP not verified
  function gateProceed() {
    var $opt = $("#groupCategory option:selected");
    var isPrivate = $opt.length && $opt.attr("code") === "PRIVATE";
    var verified  = $("#plumberOtpVerified").val() === "Y";
    if ($("#proceedId").length) $("#proceedId").prop("disabled", isPrivate && !verified);
  }

  // -------------------- actions --------------------
  function sendPlumberOtp(btn) {
    try {
      var theForm = getFormFrom(btn);

      var plumberId = getPlumberId();
      if (!plumberId || plumberId === "0") {
        note("error", "Please select a registered plumber first.");
        return;
      }

      // Base: full form serialization (if available)
      var req = (typeof __serializeForm === "function")
        ? __serializeForm(theForm)
        : $(theForm).serialize();

      // Ensure critical fields are present even if serialize skips disabled fields
      var extra = {
        "csmrInfo.plumId": plumberId,
        "reqDTO.isULBRegisterd": getRegisteredFlag(),
        "plumberContactNo": $("#plumberContactNo").val(),
        "plumberEmailId":   $("#plumberEmailId").val()
      };

      // If req is string (from jQuery .serialize()), convert to object
      if (typeof req === "string") {
        var obj = {};
        req.split("&").forEach(function (kv) {
          var p = kv.split("=");
          obj[decodeURIComponent(p[0])] = decodeURIComponent((p[1] || "").replace(/\+/g, " "));
        });
        req = obj;
      }
      $.extend(req, extra);

      var url = $(theForm).attr("action") + "?sendPlumberOtp";
      var res = ajaxPost(url, req, btn);
      if (!$.isPlainObject(res)) {
        alert("Invalid response while sending OTP.");
        return;
      }

      var r = normResp(res, "OTP sent.", "Failed to send OTP.");
      $("#otpStatus")
        .removeClass()
        .addClass(r.ok ? "label label-success" : "label label-danger")
        .text(r.ok ? "OTP Sent!" : r.msg);

      note(r.ok ? "info" : "error", r.msg);

      if (r.ok) {
        $(btn).prop("disabled", true).text("Resend in 60s");
        setTimeout(function () { $(btn).prop("disabled", false).text("Resend OTP"); }, 60000);
      } else {
        $(btn).prop("disabled", false).text("Send OTP");
      }
    } catch (e) {
      console.error("sendPlumberOtp error:", e);
      alert("Could not send OTP. Please try again.");
    }
  }

  function verifyPlumberOtp(btn) {
    try {
      var theForm = getFormFrom(btn);

      var otp = $("#enteredOtp").val();
      if (!otp || otp.length !== 6 || !/^\d{6}$/.test(otp)) {
        note("error", "Please enter a valid 6-digit OTP.");
        return;
      }

      var plumberId = getPlumberId();
      if (!plumberId || plumberId === "0") {
        note("error", "Please select a registered plumber first.");
        return;
      }

      var req = (typeof __serializeForm === "function")
        ? __serializeForm(theForm)
        : $(theForm).serialize();

      if (typeof req === "string") {
        var obj = {};
        req.split("&").forEach(function (kv) {
          var p = kv.split("=");
          obj[decodeURIComponent(p[0])] = decodeURIComponent((p[1] || "").replace(/\+/g, " "));
        });
        req = obj;
      }

      $.extend(req, {
        "enteredOtp": otp,
        "csmrInfo.plumId": plumberId,
        "reqDTO.isULBRegisterd": getRegisteredFlag()
      });

      var url = $(theForm).attr("action") + "?verifyPlumberOtp";
      var res = ajaxPost(url, req, btn);
      if (!$.isPlainObject(res)) {
        alert("Invalid response while verifying OTP.");
        return;
      }

      var r = normResp(res, "OTP verified.", "OTP verification failed.");
      if (r.ok) {
        $("#otpStatus").removeClass().addClass("label label-success").text("Verified");
        $("#plumberOtpVerified").val("Y");
        note("success", r.msg);
        $("#btnSendPlumberOtp").prop("disabled", true).text("OTP Verified");
      } else {
        $("#otpStatus").removeClass().addClass("label label-danger").text("Invalid");
        $("#plumberOtpVerified").val("N");
        note("error", r.msg);
      }
      gateProceed();
    } catch (e) {
      console.error("verifyPlumberOtp error:", e);
      alert("Could not verify OTP. Please try again.");
    }
  }

  // -------------------- expose + wire --------------------
  global.sendPlumberOtp   = sendPlumberOtp;
  global.verifyPlumberOtp = verifyPlumberOtp;

  $(function () {
    // Ensure hidden flag exists even if not rendered on some screens
    if (!$("#plumberOtpVerified").length) {
      $("<input>", {
        type: "hidden",
        id: "plumberOtpVerified",
        name: "plumberOtpVerified",
        value: "N"
      }).appendTo("body");
    }

    // Initial state
    if (!$("#plumberOtpVerified").val()) $("#plumberOtpVerified").val("N");
    gateProceed();

    // Re-evaluate proceed state when group changes
    $("#groupCategory").off("change.otpGate").on("change.otpGate", gateProceed);

    // Buttons with double-click protection
    $("#btnSendPlumberOtp")
      .off("click.otp")
      .on("click.otp", function () { withBusy(this, function () { sendPlumberOtp(this); }); });

    $("#btnVerifyPlumberOtp")
      .off("click.otp")
      .on("click.otp", function () { withBusy(this, function () { verifyPlumberOtp(this); }); });

    // Keep plumber contact/email in sync + reset OTP state on plumber change
    if (typeof showPlumberDetails === "function") {
      $("#plumberName").off("change.otp").on("change.otp", function () {
        showPlumberDetails();
        $("#enteredOtp").val("");
        $("#otpStatus").removeClass().text("");
        $("#plumberOtpVerified").val("N");
        $("#btnSendPlumberOtp").prop("disabled", false).text("Send OTP");
        gateProceed();
      });
    }
  });
})(window, jQuery);
