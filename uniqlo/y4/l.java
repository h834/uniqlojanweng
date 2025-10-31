package y4;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* compiled from: FragmentTransitionSupport.java */
/* loaded from: classes.dex */
public final class l extends z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f36580a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f36581b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36582c = null;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f36583d = null;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f36585f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f36586g;

    public l(k kVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f36586g = kVar;
        this.f36580a = obj;
        this.f36581b = arrayList;
        this.f36584e = obj2;
        this.f36585f = arrayList2;
    }

    @Override // y4.w.d
    public final void c(@NonNull w wVar) {
        wVar.y(this);
    }

    @Override // y4.z, y4.w.d
    public final void d(@NonNull w wVar) {
        k kVar = this.f36586g;
        Object obj = this.f36580a;
        if (obj != null) {
            kVar.s(obj, this.f36581b, null);
        }
        Object obj2 = this.f36582c;
        if (obj2 != null) {
            kVar.s(obj2, this.f36583d, null);
        }
        Object obj3 = this.f36584e;
        if (obj3 != null) {
            kVar.s(obj3, this.f36585f, null);
        }
    }
}
