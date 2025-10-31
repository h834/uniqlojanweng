package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* compiled from: FragmentTransitionCompat21.java */
/* loaded from: classes.dex */
public final class w0 implements Transition.TransitionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3596a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3597b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3598c = null;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3599d = null;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3600e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3601f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f3602g;

    public w0(v0 v0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f3602g = v0Var;
        this.f3596a = obj;
        this.f3597b = arrayList;
        this.f3600e = obj2;
        this.f3601f = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        v0 v0Var = this.f3602g;
        Object obj = this.f3596a;
        if (obj != null) {
            v0Var.t(obj, this.f3597b, null);
        }
        Object obj2 = this.f3598c;
        if (obj2 != null) {
            v0Var.t(obj2, this.f3599d, null);
        }
        Object obj3 = this.f3600e;
        if (obj3 != null) {
            v0Var.t(obj3, this.f3601f, null);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }
}
