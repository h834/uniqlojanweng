package a7;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import java.util.HashSet;

/* compiled from: SupportRequestManagerFragment.java */
/* loaded from: classes.dex */
public class o extends Fragment {

    /* renamed from: f0, reason: collision with root package name */
    public final a7.a f378f0;
    public final a g0;

    /* renamed from: h0, reason: collision with root package name */
    public final HashSet f379h0;

    /* renamed from: i0, reason: collision with root package name */
    public o f380i0;

    /* renamed from: j0, reason: collision with root package name */
    public com.bumptech.glide.j f381j0;

    /* renamed from: k0, reason: collision with root package name */
    public Fragment f382k0;

    /* compiled from: SupportRequestManagerFragment.java */
    /* loaded from: classes.dex */
    public class a implements m {
        public a() {
        }

        public final String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        a7.a aVar = new a7.a();
        this.g0 = new a();
        this.f379h0 = new HashSet();
        this.f378f0 = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment] */
    @Override // androidx.fragment.app.Fragment
    public final void J(Context context) {
        super.J(context);
        o oVar = this;
        while (true) {
            ?? r02 = oVar.D;
            if (r02 == 0) {
                break;
            } else {
                oVar = r02;
            }
        }
        h0 h0Var = oVar.A;
        if (h0Var == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                s0(u(), h0Var);
            } catch (IllegalStateException e10) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e10);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.M = true;
        this.f378f0.c();
        o oVar = this.f380i0;
        if (oVar != null) {
            oVar.f379h0.remove(this);
            this.f380i0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void P() {
        this.M = true;
        this.f382k0 = null;
        o oVar = this.f380i0;
        if (oVar != null) {
            oVar.f379h0.remove(this);
            this.f380i0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void X() {
        this.M = true;
        this.f378f0.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        this.M = true;
        this.f378f0.e();
    }

    public final void s0(@NonNull Context context, @NonNull h0 h0Var) {
        o oVar = this.f380i0;
        if (oVar != null) {
            oVar.f379h0.remove(this);
            this.f380i0 = null;
        }
        l lVar = com.bumptech.glide.c.b(context).f7869f;
        lVar.getClass();
        o h = lVar.h(h0Var, null, l.i(context));
        this.f380i0 = h;
        if (!equals(h)) {
            this.f380i0.f379h0.add(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{parent=");
        Fragment fragment = this.D;
        if (fragment == null) {
            fragment = this.f382k0;
        }
        sb2.append(fragment);
        sb2.append("}");
        return sb2.toString();
    }
}
