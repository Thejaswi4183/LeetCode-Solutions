package FirstBadVersion;

public class VersionControl {

    private final int firstBad;

    public VersionControl() {
        firstBad = 4;
    }

    public boolean isBadVersion(int version) {
        return version >= firstBad;
    }
}
