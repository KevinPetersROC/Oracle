package productionline;

public enum ItemType
{
    Audio("AU"),
    Visual("VI"),
    AudioMobile("AM"),
    VisualMobile("VM");

    private String code;

    private ItemType(String code)
    {
        this.code = code;
    }

    public String getCode()
    {
        return code;
    }
}
