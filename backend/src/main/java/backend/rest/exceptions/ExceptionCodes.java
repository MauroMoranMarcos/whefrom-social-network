package backend.rest.exceptions;

public class ExceptionCodes {

    private ExceptionCodes() {}

    public static final String REPORT_ALREADY_RESOLVED_EXCEPTION_CODE = "project.exceptions.ReportAlreadyResolvedException";

    public static final String BRAND_NOT_VERIFIED_EXCEPTION_CODE = "project.exceptions.BrandNotVerifiedException";
    public static final String INVALID_END_DATE_EXCEPTION_CODE = "project.exceptions.InvalidEndDateException";
    public static final String REWARD_ALREADY_HIDDEN_EXCEPTION_CODE = "project.exceptions.RewardAlreadyHiddenException";
    public static final String REWARD_NOT_HIDDEN_EXCEPTION_CODE = "project.exceptions.RewardNotHiddenExceptionCode";
    public static final String HIDDEN_REWARD_EXCEPTION_CODE = "project.exceptions.HiddenRewardException";
    public static final String REWARD_NOT_CLAIMABLE_EXCEPTION_CODE = "project.exceptions.RewardNotClaimableException";
    public static final String VERIFICATION_REQUEST_ALREADY_EXISTS_EXCEPTION_CODE = "project.exceptions.VerificationRequestAlreadyExistsException";

    public static final String SILENCED_EXCEPTION_CODE = "project.exceptions.SilencedException";
    public static final String IMAGE_ALREADY_HIDDEN_EXCEPTION_CODE = "project.exceptions.ImageAlreadyHiddenException";
    public static final String IMAGE_NOT_HIDDEN_EXCEPTION_CODE = "project.exceptions.ImageNotHiddenException";
    public static final String CATEGORY_NOT_ACTIVE_EXCEPTION_CODE = "project.exceptions.CategoryNotActiveException";
    public static final String INVALID_LINK_EXCEPTION_CODE = "project.exceptions.InvalidLinkException";
    public static final String IMAGE_ALREADY_LIKED_EXCEPTION_CODE = "project.exceptions.ImageAlreadyLikedException";
    public static final String IMAGE_NOT_LIKED_EXCEPTION_CODE = "project.exceptions.ImageNotLikedException";
    public static final String EMPTY_COMMENT_EXCEPTION_CODE = "project.exceptions.EmptyCommentException";
    public static final String TAG_ALREADY_LIKED_EXCEPTION_CODE = "project.exceptions.TagAlreadyLikedException";
    public static final String TAG_NOT_LIKED_EXCEPTION_CODE = "project.exceptions.TagNotLikedException";
    public static final String REPORT_ALREADY_GIVEN_EXCEPTION_CODE = "project.exceptions.ReportImageAlreadyGivenException";

    public static final String FOLLOW_REQUEST_NOT_FOUND_EXCEPTION_CODE = "project.exceptions.FollowRequestNotFoundException";
    public static final String USER_ALREADY_REQUESTED_EXCEPTION_CODE = "project.exceptions.UserAlreadyRequestedException";
    public static final String USER_NOT_FOLLOWED_EXCEPTION_CODE = "project.exceptions.UserNotFollowedException";
    public static final String USER_ALREADY_FOLLOWED_EXCEPTION_CODE = "project.exceptions.UserAlreadyFollowedException";
    public static final String WRONG_VERIFICATION_CODE_EXCEPTION_CODE = "project.exceptions.WrongVerificationCodeException";
    public static final String EMAIL_NOT_FOUND_EXCEPTION_CODE = "project.exceptions.EmailNotFoundException";
    public static final String INCORRECT_PASSWORD_EXCEPTION_CODE = "project.exceptions.IncorrectPasswordException";
    public static final String BLOCKED_EXCEPTION_CODE = "project.exceptions.BlockedExceptionCode";
    public static final String INCORRECT_LOGIN_EXCEPTION_CODE = "project.exceptions.IncorrectLoginException";
    public static final String INVALID_BIRTH_DATE_EXCEPTION_CODE = "project.exceptions.InvalidBirthDateException";
}
