package um;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreSelectionUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f32734a;

    public g(b bVar) {
        this.f32734a = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Integer num;
        int i10;
        qm.f it = (qm.f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<qm.h> list = it.f28565d;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        int i11 = it.f28563b;
        b bVar = this.f32734a;
        if (i10 <= i11) {
            bVar.E5();
        } else {
            bVar.f32699l++;
        }
    }
}
