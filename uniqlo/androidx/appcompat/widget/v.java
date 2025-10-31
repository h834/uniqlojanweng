package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.widget.w;

/* compiled from: AppCompatSpinner.java */
/* loaded from: classes.dex */
public final class v extends k0 {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ w.g f2710r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ w f2711s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, View view, w.g gVar) {
        super(view);
        this.f2711s = wVar;
        this.f2710r = gVar;
    }

    @Override // androidx.appcompat.widget.k0
    public final n.f b() {
        return this.f2710r;
    }

    @Override // androidx.appcompat.widget.k0
    public final boolean c() {
        w wVar = this.f2711s;
        if (!wVar.getInternalPopup().a()) {
            wVar.f2718f.n(w.c.b(wVar), w.c.a(wVar));
            return true;
        }
        return true;
    }
}
