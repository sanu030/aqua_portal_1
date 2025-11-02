;(function($){
/**
 * jqGrid English Translation
 * Tony Tomov tony@trirand.com
 * http://trirand.com/blog/ 
 * Dual licensed under the MIT and GPL licenses:
 * http://www.opensource.org/licenses/mit-license.php
 * http://www.gnu.org/licenses/gpl.html
**/
$.jgrid = $.jgrid || {};
$.extend($.jgrid,{
	defaults : {
		recordtext: "{0} - {1} का {2} देखें",
		emptyrecords: "देखने के लिए कोई विवरण नहीं",
		loadtext: "लोड हो रहा है...",
		pgtext : "{1} का पृष्ठ {0}"
	},
	search : {
		caption: "खोज...",
		Find: "ढूंढना",
		Reset: "रीसेट",
		odata: [{ oper:'eq', text:'समान'},{ oper:'ne', text:'सम नही'},{ oper:'lt', text:'कम'},{ oper:'le', text:'कम या बराबर'},{ oper:'gt', text:'बृहत्तर'},{ oper:'ge', text:'अधिक या बराबर'},{ oper:'bw', text:'साथ शुरू होता है'},{ oper:'bn', text:'के साथ शुरू नहीं होता है'},{ oper:'in', text:'में है'},{ oper:'ni', text:'इसमें नहीं है'},{ oper:'ew', text:'के साथ समाप्त होता है'},{ oper:'en', text:'साथ समाप्त नहीं होता'},{ oper:'cn', text:'शामिल'},{ oper:'nc', text:'शामिल नहीं है'}],
		groupOps: [	{ op: "AND", text: "सब" },	{ op: "OR",  text: "कोई भी" }	]
	},
	edit : {
		addCaption: "रिकॉर्ड जोड़ें",
		editCaption: "रिकॉर्ड संपादित करें",
		bSubmit: "जमा करें",
		bCancel: "रद्द करना",
		bClose: "बंद करे",
		saveData: "डेटा बदल दिया गया है! परिवर्तनों को सुरक्षित करें?",
		bYes : "हाँ",
		bNo : "नहीं",
		bExit : "रद्द करना",
		msg: {
			required:"क्षेत्र की आवश्यकता है",
			number:"कृपया, वैध संख्या दर्ज करें",
			minValue:"मान से अधिक या बराबर होना चाहिए",
			maxValue:"मान कम या बराबर होना चाहिए",
			email: "वैध ई-मेल नहीं है",
			integer: "कृपया, वैध पूर्णांक मान दर्ज करें",
			date: "कृपया मान्य दिनांक मान दर्ज करें",
			url: "वैध यूआरएल नहीं है। उपसर्ग आवश्यक है ('http://' or 'https://')",
			nodefined : "परिभाषित नहीं है!",
			novalue : "वापसी मूल्य की आवश्यकता है!",
			customarray : "कस्टम फ़ंक्शन सरणी वापस करनी चाहिए!",
			customfcheck : "कस्टम जांच के मामले में कस्टम फ़ंक्शन मौजूद होना चाहिए!"
			
		}
	},
	view : {
		caption: "रिकॉर्ड देखें",
		bClose: "बंद करे"
	},
	del : {
		caption: "हटाना",
		msg: "चयनित रिकॉर्ड हटाएं?",
		bSubmit: "हटाना",
		bCancel: "रद्द करना"
	},
	nav : {
		edittext: "",
		edittitle: "चयनित पंक्ति संपादित करें",
		addtext:"",
		addtitle: "नई पंक्ति जोड़ें",
		deltext: "",
		deltitle: "चयनित पंक्ति हटाएं",
		searchtext: "",
		searchtitle: "रिकॉर्ड खोजें",
		refreshtext: "",
		refreshtitle: "ग्रिड रीलोड करें",
		alertcap: "चेतावनी",
		alerttext: "कृपया, पंक्ति का चयन करें",
		viewtext: "",
		viewtitle: "चयनित पंक्ति देखें"
	},
	col : {
		caption: "कॉलम का चयन करें",
		bSubmit: "ठीक",
		bCancel: "रद्द करना"
	},
	errors : {
		errcap : "त्रुटि",
		nourl : "कोई यूआरएल सेट नहीं है",
		norecords: "प्रक्रिया के लिए कोई रिकॉर्ड नहीं है",
		model : "Length of colNames <> colModel!"
	},
	formatter : {
		integer : {thousandsSeparator: ",", defaultValue: '0'},
		number : {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 2, defaultValue: '0.00'},
		currency : {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 2, prefix: "", suffix:"", defaultValue: '0.00'},
		date : {
			dayNames:   [
				"Sun", "Mon", "Tue", "Wed", "Thr", "Fri", "Sat",
				"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"
			],
			monthNames: [
				"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec",
				"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"
			],
			AmPm : ["am","pm","AM","PM"],
			S: function (j) {return j < 11 || j > 13 ? ['st', 'nd', 'rd', 'th'][Math.min((j - 1) % 10, 3)] : 'th';},
			srcformat: 'Y-m-d',
			newformat: 'n/j/Y',
			parseRe : /[Tt\\\/:_;.,\t\s-]/,
			masks : {
				// see http://php.net/manual/en/function.date.php for PHP format used in jqGrid
				// and see http://docs.jquery.com/UI/Datepicker/formatDate
				// and https://github.com/jquery/globalize#dates for alternative formats used frequently
				// one can find on https://github.com/jquery/globalize/tree/master/lib/cultures many
				// information about date, time, numbers and currency formats used in different countries
				// one should just convert the information in PHP format
				ISO8601Long:"Y-m-d H:i:s",
				ISO8601Short:"Y-m-d",
				// short date:
				//    n - Numeric representation of a month, without leading zeros
				//    j - Day of the month without leading zeros
				//    Y - A full numeric representation of a year, 4 digits
				// example: 3/1/2012 which means 1 March 2012
				ShortDate: "n/j/Y", // in jQuery UI Datepicker: "M/d/yyyy"
				// long date:
				//    l - A full textual representation of the day of the week
				//    F - A full textual representation of a month
				//    d - Day of the month, 2 digits with leading zeros
				//    Y - A full numeric representation of a year, 4 digits
				LongDate: "l, F d, Y", // in jQuery UI Datepicker: "dddd, MMMM dd, yyyy"
				// long date with long time:
				//    l - A full textual representation of the day of the week
				//    F - A full textual representation of a month
				//    d - Day of the month, 2 digits with leading zeros
				//    Y - A full numeric representation of a year, 4 digits
				//    g - 12-hour format of an hour without leading zeros
				//    i - Minutes with leading zeros
				//    s - Seconds, with leading zeros
				//    A - Uppercase Ante meridiem and Post meridiem (AM or PM)
				FullDateTime: "l, F d, Y g:i:s A", // in jQuery UI Datepicker: "dddd, MMMM dd, yyyy h:mm:ss tt"
				// month day:
				//    F - A full textual representation of a month
				//    d - Day of the month, 2 digits with leading zeros
				MonthDay: "F d", // in jQuery UI Datepicker: "MMMM dd"
				// short time (without seconds)
				//    g - 12-hour format of an hour without leading zeros
				//    i - Minutes with leading zeros
				//    A - Uppercase Ante meridiem and Post meridiem (AM or PM)
				ShortTime: "g:i A", // in jQuery UI Datepicker: "h:mm tt"
				// long time (with seconds)
				//    g - 12-hour format of an hour without leading zeros
				//    i - Minutes with leading zeros
				//    s - Seconds, with leading zeros
				//    A - Uppercase Ante meridiem and Post meridiem (AM or PM)
				LongTime: "g:i:s A", // in jQuery UI Datepicker: "h:mm:ss tt"
				SortableDateTime: "Y-m-d\\TH:i:s",
				UniversalSortableDateTime: "Y-m-d H:i:sO",
				// month with year
				//    Y - A full numeric representation of a year, 4 digits
				//    F - A full textual representation of a month
				YearMonth: "F, Y" // in jQuery UI Datepicker: "MMMM, yyyy"
			},
			reformatAfterEdit : false
		},
		baseLinkUrl: '',
		showAction: '',
		target: '',
		checkbox : {disabled:true},
		idName : 'id'
	}
});
})(jQuery);
