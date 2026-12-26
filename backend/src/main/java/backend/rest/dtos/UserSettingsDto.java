package backend.rest.dtos;

public class UserSettingsDto {

    private final Long id;
    private final Boolean privacyPublic;
    private final Boolean notifyMe;
    private final Boolean showUplRewardHelp;
    private final Boolean showUplImageHelp;

    public UserSettingsDto(Long id, Boolean privacyPublic, Boolean notifyMe, Boolean showUplRewardHelp, Boolean showUplImageHelp) {
        this.id = id;
        this.privacyPublic = privacyPublic;
        this.notifyMe = notifyMe;
        this.showUplRewardHelp = showUplRewardHelp;
        this.showUplImageHelp = showUplImageHelp;
    }

    public Long getId() {
        return id;
    }

    public Boolean getPrivacyPublic() {
        return privacyPublic;
    }

    public Boolean getNotifyMe() {
        return notifyMe;
    }

    public Boolean getShowUplRewardHelp() {
        return showUplRewardHelp;
    }

    public Boolean getShowUplImageHelp() {
        return showUplImageHelp;
    }

}
