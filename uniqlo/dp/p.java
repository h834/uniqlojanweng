package dp;

import android.content.Intent;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseWebFragment.kt */
/* loaded from: classes2.dex */
public final class p extends g.a<Unit, String> {
    @Override // g.a
    public final Intent a(androidx.activity.k context, Object obj) {
        Unit input = (Unit) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        return intent;
    }

    @Override // g.a
    public final Object c(Intent intent, int i10) {
        Uri data;
        if (i10 == -1 && intent != null && (data = intent.getData()) != null) {
            return data.toString();
        }
        return null;
    }
}
