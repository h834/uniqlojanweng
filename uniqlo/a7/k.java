package a7;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.HashSet;

/* compiled from: RequestManagerFragment.java */
@Deprecated
/* loaded from: classes.dex */
public final class k extends Fragment {

    /* renamed from: a, reason: collision with root package name */
    public final a7.a f360a;

    /* renamed from: b, reason: collision with root package name */
    public final a f361b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f362c;

    /* renamed from: d, reason: collision with root package name */
    public com.bumptech.glide.j f363d;

    /* renamed from: e, reason: collision with root package name */
    public k f364e;

    /* renamed from: f, reason: collision with root package name */
    public Fragment f365f;

    /* compiled from: RequestManagerFragment.java */
    /* loaded from: classes.dex */
    public class a implements m {
        public a() {
        }

        public final String toString() {
            return super.toString() + "{fragment=" + k.this + "}";
        }
    }

    public k() {
        a7.a aVar = new a7.a();
        this.f361b = new a();
        this.f362c = new HashSet();
        this.f360a = aVar;
    }

    public final void a(@NonNull Activity activity) {
        k kVar = this.f364e;
        if (kVar != null) {
            kVar.f362c.remove(this);
            this.f364e = null;
        }
        l lVar = com.bumptech.glide.c.b(activity).f7869f;
        lVar.getClass();
        k g4 = lVar.g(activity.getFragmentManager(), null, l.i(activity));
        this.f364e = g4;
        if (!equals(g4)) {
            this.f364e.f362c.add(this);
        }
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException e10) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e10);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f360a.c();
        k kVar = this.f364e;
        if (kVar != null) {
            kVar.f362c.remove(this);
            this.f364e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        k kVar = this.f364e;
        if (kVar != null) {
            kVar.f362c.remove(this);
            this.f364e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f360a.d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f360a.e();
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.f365f;
        }
        sb2.append(parentFragment);
        sb2.append("}");
        return sb2.toString();
    }
}
