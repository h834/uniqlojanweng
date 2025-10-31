package y4;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: Visibility.java */
/* loaded from: classes.dex */
public final class l0 extends z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f36587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f36588b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f36589c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f36590d;

    public l0(m0 m0Var, ViewGroup viewGroup, View view, View view2) {
        this.f36590d = m0Var;
        this.f36587a = viewGroup;
        this.f36588b = view;
        this.f36589c = view2;
    }

    @Override // y4.z, y4.w.d
    public final void a() {
        this.f36587a.getOverlay().remove(this.f36588b);
    }

    @Override // y4.w.d
    public final void c(@NonNull w wVar) {
        this.f36589c.setTag(R.id.save_overlay_view, null);
        this.f36587a.getOverlay().remove(this.f36588b);
        wVar.y(this);
    }

    @Override // y4.z, y4.w.d
    public final void e() {
        View view = this.f36588b;
        if (view.getParent() == null) {
            this.f36587a.getOverlay().add(view);
        } else {
            this.f36590d.cancel();
        }
    }
}
