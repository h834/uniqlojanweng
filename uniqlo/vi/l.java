package vi;

import java.util.Comparator;
import ui.r;

/* compiled from: PreviewScalingStrategy.java */
/* loaded from: classes2.dex */
public final class l implements Comparator<r> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f33494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f33495b;

    public l(m mVar, r rVar) {
        this.f33495b = mVar;
        this.f33494a = rVar;
    }

    @Override // java.util.Comparator
    public final int compare(r rVar, r rVar2) {
        m mVar = this.f33495b;
        r rVar3 = this.f33494a;
        return Float.compare(mVar.a(rVar2, rVar3), mVar.a(rVar, rVar3));
    }
}
