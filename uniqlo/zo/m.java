package zo;

import gk.a0;
import kotlin.jvm.functions.Function1;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<a0, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f39196a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(a aVar) {
        super(1);
        this.f39196a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(a0 a0Var) {
        String str;
        Integer label = a0Var.getLabel();
        if (label != null) {
            str = this.f39196a.y(label.intValue());
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
