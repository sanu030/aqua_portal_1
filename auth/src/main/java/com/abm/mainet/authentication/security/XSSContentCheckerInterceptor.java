package com.abm.mainet.authentication.security;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

public class XSSContentCheckerInterceptor extends HttpServletRequestWrapper {

    private static List<Pattern> patternLookUp = new ArrayList<>();

    public XSSContentCheckerInterceptor(final HttpServletRequest request) {
        super(request);
    }

    @Override
    public String[] getParameterValues(final String parameter) {

        final String[] values = super.getParameterValues(parameter);
        if (values == null) {
            return null;
        }
        final int count = values.length;

        final String[] encodedValues = new String[count];

        for (int i = 0; i < count; i++) {
            encodedValues[i] = stripXSS(values[i]);
        }
        return encodedValues;

    }

    @Override

    public String getParameter(final String parameter) {
        final String value = super.getParameter(parameter);

        return stripXSS(value);

    }

    @Override

    public String getHeader(final String name) {
        final String value = super.getHeader(name);
        return stripXSS(value);

    }

    private String stripXSS(String value) {
        if (value != null) {
            for (final Pattern pattern : getPatternLookUp()) {
                if (pattern.matcher(value).find()) {
                    value = stripXSS(pattern.matcher(value).replaceAll(""));
                }
            }
        }
        return value;
    }

    public static void setPatternList() {
        getPatternLookUp().add(Pattern.compile("<script>(.*?)</script>", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("src[\r\n]*=[\r\n]*\\\'(.*?)\\\'",
                Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL));
        getPatternLookUp().add(Pattern.compile("src[\r\n]*=[\r\n]*\\\"(.*?)\\\"",
                Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL));
        getPatternLookUp().add(Pattern.compile("</script>", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("<script(.*?)>", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL));
        getPatternLookUp().add(Pattern.compile("eval\\((.*?)\\)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL));
        getPatternLookUp()
                .add(Pattern.compile("expression\\((.*?)\\)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL));
        getPatternLookUp().add(Pattern.compile("javascript:", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("vbscript:", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("onload(.*?)=", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL));
        getPatternLookUp().add(Pattern.compile("\\.\\/", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("\\.\\.\\/", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("<html>(.*?)</html>", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("<embed(.*?)>", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("<img .*?>", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("<img .*?", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("(<svg)([^<]*|[^>]*)", Pattern.CASE_INSENSITIVE));
        getPatternLookUp().add(Pattern.compile("onerror(.*?)=", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL));
        getPatternLookUp().add(Pattern.compile("<a .*?>(.*?)</a>", Pattern.CASE_INSENSITIVE));

    }

    private static List<Pattern> getPatternLookUp() {
        return patternLookUp;
    }

}
