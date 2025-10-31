package yo;

import android.content.Context;
import gk.q;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<q, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f37719a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context) {
        super(1);
        this.f37719a = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(q qVar) {
        q it = qVar;
        Intrinsics.checkNotNullParameter(it, "it");
        int label = it.getLabel();
        Context context = this.f37719a;
        Intrinsics.checkNotNullExpressionValue(context, "$context");
        Intrinsics.checkNotNullParameter(context, "context");
        CharSequence text = context.getText(label);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }
}
