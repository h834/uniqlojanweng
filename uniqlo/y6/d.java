package y6;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import n6.v;

/* compiled from: GifDrawableEncoder.java */
/* loaded from: classes.dex */
public final class d implements k6.j<c> {
    @Override // k6.d
    public final boolean a(@NonNull Object obj, @NonNull File file, @NonNull k6.g gVar) {
        try {
            h7.a.b(((c) ((v) obj).get()).f36672a.f36682a.f36684a.a().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            }
            return false;
        }
    }

    @Override // k6.j
    @NonNull
    public final k6.c b(@NonNull k6.g gVar) {
        return k6.c.SOURCE;
    }
}
