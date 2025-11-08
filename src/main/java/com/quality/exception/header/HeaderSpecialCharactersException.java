package com.quality.exception.header;

import com.quality.validation.ErrorCodeConstants;
import com.quality.validation.HeaderConstants;

/**
 * Exception thrown when a header contains invalid special characters.
 */
public class HeaderSpecialCharactersException extends HeaderException {

    public HeaderSpecialCharactersException(String headerName, String invalidValue) {
        super(
                headerName + " header contains special characters",
                headerName,
                invalidValue,
                ErrorCodeConstants.TYPE_CODE,
                ErrorCodeConstants.TYPE,
                ErrorCodeConstants.SUBTYPE_CODE_SPECIAL_CHARS,
                ErrorCodeConstants.SUBTYPE_SPECIAL_CHARS
        );
    }

    @Override
    public String getCorrectFormat() {
        return HeaderConstants.CORRECT_FORMAT_MESSAGE;
    }

    @Override
    public String getDocumentationUrl() {
        return ErrorCodeConstants.DOCUMENTATION_BASE_URL + ErrorCodeConstants.SUBTYPE_CODE_SPECIAL_CHARS;
    }
}
