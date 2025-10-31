package bd;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;

/* compiled from: TypefaceUtils.java */
/* loaded from: classes2.dex */
public final class g {
    public static Typeface a(@NonNull Configuration configuration, @NonNull Typeface typeface) {
        int i10;
        int i11;
        int i12;
        if (Build.VERSION.SDK_INT >= 31) {
            i10 = configuration.fontWeightAdjustment;
            if (i10 != Integer.MAX_VALUE) {
                i11 = configuration.fontWeightAdjustment;
                if (i11 != 0 && typeface != null) {
                    int weight = typeface.getWeight();
                    i12 = configuration.fontWeightAdjustment;
                    return Typeface.create(typeface, fe.b.j(i12 + weight, 1, CloseCodes.NORMAL_CLOSURE), typeface.isItalic());
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
