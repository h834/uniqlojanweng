package xo;

import android.content.res.Resources;
import gk.q;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreDetailsHelper.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function1<q, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Resources f36340a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Resources resources) {
        super(1);
        this.f36340a = resources;
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(q qVar) {
        q it = qVar;
        Intrinsics.checkNotNullParameter(it, "it");
        String string = this.f36340a.getString(it.getLabel());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
