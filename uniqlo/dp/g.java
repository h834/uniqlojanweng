package dp;

import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: BaseWebFragment.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f12216a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar) {
        super(0);
        this.f12216a = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        b bVar = this.f12216a;
        ValueCallback<Uri[]> valueCallback = bVar.M0;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        bVar.M0 = null;
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", bVar.f0().getPackageName(), null));
        bVar.q0(intent);
        return Unit.f21786a;
    }
}
