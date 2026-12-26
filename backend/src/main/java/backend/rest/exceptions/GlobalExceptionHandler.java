package backend.rest.exceptions;

import backend.model.exceptions.*;
import backend.rest.common.ErrorsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Locale;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private MessageSource messageSource;

    @ExceptionHandler(ReportAlreadyResolvedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleReportAlreadyResolvedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.REPORT_ALREADY_RESOLVED_EXCEPTION_CODE, null,
                ExceptionCodes.REPORT_ALREADY_RESOLVED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(BrandNotVerifiedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleBrandNotVerifiedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.BRAND_NOT_VERIFIED_EXCEPTION_CODE, null,
                ExceptionCodes.BRAND_NOT_VERIFIED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(InvalidEndDateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorsDto handleInvalidEndDateException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.INVALID_END_DATE_EXCEPTION_CODE, null,
                ExceptionCodes.INVALID_END_DATE_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(RewardAlreadyHiddenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleRewardAlreadyHiddenException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.REWARD_ALREADY_HIDDEN_EXCEPTION_CODE, null,
                ExceptionCodes.REWARD_ALREADY_HIDDEN_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(RewardNotHiddenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleRewardNotHiddenException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.REWARD_NOT_HIDDEN_EXCEPTION_CODE, null,
                ExceptionCodes.REWARD_NOT_HIDDEN_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(HiddenRewardException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleHiddenRewardException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.HIDDEN_REWARD_EXCEPTION_CODE, null,
                ExceptionCodes.HIDDEN_REWARD_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(RewardNotClaimableException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleRewardNotClaimableException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.REWARD_NOT_CLAIMABLE_EXCEPTION_CODE, null,
                ExceptionCodes.REWARD_NOT_CLAIMABLE_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(VerificationRequestAlreadyExists.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleVerificationRequestAlreadyExistsException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.VERIFICATION_REQUEST_ALREADY_EXISTS_EXCEPTION_CODE, null,
                ExceptionCodes.VERIFICATION_REQUEST_ALREADY_EXISTS_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(SilencedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleSilencedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.SILENCED_EXCEPTION_CODE, null,
                ExceptionCodes.SILENCED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(ImageAlreadyHiddenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleImageAlreadyHiddenException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.IMAGE_ALREADY_HIDDEN_EXCEPTION_CODE, null,
                ExceptionCodes.IMAGE_ALREADY_HIDDEN_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(ImageNotHiddenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleImageNotHiddenException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.IMAGE_NOT_HIDDEN_EXCEPTION_CODE, null,
                ExceptionCodes.IMAGE_NOT_HIDDEN_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(CategoryNotActiveException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleCategoryNotActive(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.CATEGORY_NOT_ACTIVE_EXCEPTION_CODE, null,
                ExceptionCodes.CATEGORY_NOT_ACTIVE_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(InvalidLinkException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorsDto handleInvalidLinkException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.INVALID_LINK_EXCEPTION_CODE, null,
                ExceptionCodes.INVALID_LINK_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(ImageAlreadyLikedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleImageAlreadyLiked(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.IMAGE_ALREADY_LIKED_EXCEPTION_CODE, null,
                ExceptionCodes.IMAGE_ALREADY_LIKED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(ImageNotLikedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleImageNotLikedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.IMAGE_NOT_LIKED_EXCEPTION_CODE, null,
                ExceptionCodes.IMAGE_NOT_LIKED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(EmptyCommentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorsDto handleEmptyCommentException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.EMPTY_COMMENT_EXCEPTION_CODE, null,
                ExceptionCodes.EMPTY_COMMENT_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(TagAlreadyLikedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleTagAlreadyLikedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.TAG_ALREADY_LIKED_EXCEPTION_CODE, null,
                ExceptionCodes.TAG_ALREADY_LIKED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(TagNotLikedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleTagNotLikedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.TAG_NOT_LIKED_EXCEPTION_CODE, null,
                ExceptionCodes.TAG_NOT_LIKED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(ReportAlreadyGivenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleReportAlreadyGivenException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.REPORT_ALREADY_GIVEN_EXCEPTION_CODE, null,
                ExceptionCodes.REPORT_ALREADY_GIVEN_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(FollowRequestNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorsDto handleFollowRequestNotFoundException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.FOLLOW_REQUEST_NOT_FOUND_EXCEPTION_CODE, null,
                ExceptionCodes.FOLLOW_REQUEST_NOT_FOUND_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(UserAlreadyRequestedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleUserAlreadyRequestedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.USER_ALREADY_REQUESTED_EXCEPTION_CODE, null,
                ExceptionCodes.USER_ALREADY_REQUESTED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(UserNotFollowedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleUserNotFollowedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.USER_NOT_FOLLOWED_EXCEPTION_CODE, null,
                ExceptionCodes.USER_NOT_FOLLOWED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(UserAlreadyFollowedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleUserAlreadyFollowedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.USER_ALREADY_FOLLOWED_EXCEPTION_CODE, null,
                ExceptionCodes.USER_ALREADY_FOLLOWED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(WrongVerificationCodeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorsDto handleWrongVerificationCodeException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.WRONG_VERIFICATION_CODE_EXCEPTION_CODE, null,
                ExceptionCodes.WRONG_VERIFICATION_CODE_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(EmailNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorsDto handleEmailNotFoundException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.EMAIL_NOT_FOUND_EXCEPTION_CODE, null,
                ExceptionCodes.EMAIL_NOT_FOUND_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(IncorrectPasswordException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorsDto handleIncorrectPasswordException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.INCORRECT_PASSWORD_EXCEPTION_CODE, null,
                ExceptionCodes.INCORRECT_PASSWORD_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(BlockedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public ErrorsDto handleBlockedException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.BLOCKED_EXCEPTION_CODE, null,
                ExceptionCodes.BLOCKED_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(IncorrectLoginException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorsDto handleIncorrectLoginException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.INCORRECT_LOGIN_EXCEPTION_CODE, null,
                ExceptionCodes.INCORRECT_LOGIN_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

    @ExceptionHandler(InvalidBirthDateException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorsDto handleInvalidBirthDateException(Locale locale) {

        String errorMessage = messageSource.getMessage(ExceptionCodes.INVALID_BIRTH_DATE_EXCEPTION_CODE, null,
                ExceptionCodes.INVALID_BIRTH_DATE_EXCEPTION_CODE, locale);

        return new ErrorsDto(errorMessage);

    }

}
