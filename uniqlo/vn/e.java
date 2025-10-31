package vn;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.Toast;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemberFragment.kt */
/* loaded from: classes2.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f33594a;

    public e(b bVar) {
        this.f33594a = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String text = (String) obj;
        Intrinsics.checkNotNullParameter(text, "instanceId");
        ts.h<Object>[] hVarArr = b.H0;
        b bVar = this.f33594a;
        Context context = bVar.g0();
        Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(VibrationEffect.createOneShot(1000L, -1));
        Context context2 = bVar.g0();
        Intrinsics.checkNotNullExpressionValue(context2, "requireContext(...)");
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Object systemService2 = context2.getSystemService("clipboard");
        Intrinsics.d(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("text", text));
        Toast.makeText(bVar.g0(), "FB InstanceId Copied", 0).show();
    }
}
