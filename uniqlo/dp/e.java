package dp;

import android.util.Base64;
import android.webkit.ValueCallback;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import zr.l0;

/* compiled from: BaseWebFragment.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f12213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12214b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, String str) {
        super(1);
        this.f12213a = bVar;
        this.f12214b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends String, ? extends String> pair) {
        Pair<? extends String, ? extends String> pair2 = pair;
        b bVar = this.f12213a;
        Map f10 = l0.f(new Pair("userAgent", "android"), new Pair("clientKey", bVar.E0().z()), new Pair("brandId", bVar.E0().y()), new Pair("garmentSku", this.f12214b), new Pair("sessionId", pair2.f21785b), new Pair("countryCode", bVar.A0().B0()), new Pair("languageCode", bVar.A0().getLocale()), new Pair("measurementSystem", bVar.E0().h0()), new Pair("token", pair2.f21784a));
        jh.h hVar = bVar.f12169r0;
        if (hVar != null) {
            String j10 = hVar.j(f10);
            Intrinsics.checkNotNullExpressionValue(j10, "toJson(...)");
            byte[] bytes = j10.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            bVar.C0().H.evaluateJavascript(a0.f.i("javascript:initializeWidget('", Base64.encodeToString(bytes, 2), "')"), new ValueCallback() { // from class: dp.d
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    vt.a.f33658a.a(a0.a.k("setBodyGramData ", (String) obj), new Object[0]);
                }
            });
            return Unit.f21786a;
        }
        Intrinsics.k("gson");
        throw null;
    }
}
