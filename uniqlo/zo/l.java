package zo;

import gk.z;
import kotlin.jvm.functions.Function1;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class l extends ms.j implements Function1<z, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f39195a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(a aVar) {
        super(1);
        this.f39195a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(z zVar) {
        String str;
        Integer label = zVar.getLabel();
        if (label != null) {
            str = this.f39195a.y(label.intValue());
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
