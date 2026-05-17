package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Builder
public class Contact {

    @Builder.Default
    private String firstname = "";
    @Builder.Default
    private String lasttname = "Test";
    @Builder.Default
    private String officephone = "";
    @Builder.Default
    private String mobilephone = "";
    @Builder.Default
    private String jobtitle = "";
    @Builder.Default
    private String department = "";
    @Builder.Default
    private String fax = "";
    @Builder.Default
    private String primaryaddress = "";
    @Builder.Default
    private String otheraddress = "";
    @Builder.Default
    private String leadsource = "";
    @Builder.Default
    private String city = "";
    @Builder.Default
    private String state = "";
    @Builder.Default
    private String code = "";
    @Builder.Default
    private String country = "";
    @Builder.Default
    private String description = "";
    private boolean optedOut;
    private boolean invalid;
}
