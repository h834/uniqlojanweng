package g;

import android.content.Intent;
import androidx.activity.k;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityResultContracts.kt */
/* loaded from: classes.dex */
public final class e extends a<Intent, f.a> {
    @Override // g.a
    public final Intent a(k context, Object obj) {
        Intent input = (Intent) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return input;
    }

    @Override // g.a
    public final Object c(Intent intent, int i10) {
        return new f.a(intent, i10);
    }
}
