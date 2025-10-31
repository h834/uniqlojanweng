package nd;

import androidx.annotation.NonNull;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public abstract class c {
    @NonNull
    public static o c() {
        byte b9 = (byte) (((byte) 1) | 2);
        if (b9 != 3) {
            StringBuilder sb2 = new StringBuilder();
            if ((b9 & 1) == 0) {
                sb2.append(" appUpdateType");
            }
            if ((b9 & 2) == 0) {
                sb2.append(" allowAssetPackDeletion");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
        }
        return new o(0, false);
    }

    public abstract boolean a();

    public abstract int b();
}
