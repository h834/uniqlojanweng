package yb;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public enum i {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');

    private final char zzl;

    i(char c10) {
        this.zzl = c10;
    }

    public static i zza(char c10) {
        for (i iVar : values()) {
            if (iVar.zzl == c10) {
                return iVar;
            }
        }
        return UNSET;
    }
}
