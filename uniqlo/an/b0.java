package an;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureFlagsConfiguration.kt */
/* loaded from: classes2.dex */
public final class b0 extends ms.j implements Function0<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1<w0<Object>, Unit> f1311a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b0(Function1<? super w0<Object>, Unit> function1) {
        super(0);
        this.f1311a = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        w0<Object> w0Var = new w0<>();
        this.f1311a.invoke(w0Var);
        String lang = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(lang, "getLanguage(...)");
        Intrinsics.checkNotNullParameter(lang, "lang");
        LinkedHashMap linkedHashMap = w0Var.f1768a;
        Object obj = linkedHashMap.get(lang);
        if (obj == null) {
            return ((Map.Entry) zr.z.s(linkedHashMap.entrySet())).getValue();
        }
        return obj;
    }
}
