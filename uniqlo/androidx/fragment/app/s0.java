package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.lifecycle.k;
import java.util.ArrayList;

/* compiled from: FragmentTransaction.java */
/* loaded from: classes.dex */
public abstract class s0 {

    /* renamed from: b, reason: collision with root package name */
    public int f3556b;

    /* renamed from: c, reason: collision with root package name */
    public int f3557c;

    /* renamed from: d, reason: collision with root package name */
    public int f3558d;

    /* renamed from: e, reason: collision with root package name */
    public int f3559e;

    /* renamed from: f, reason: collision with root package name */
    public int f3560f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3561g;

    /* renamed from: i, reason: collision with root package name */
    public String f3562i;

    /* renamed from: j, reason: collision with root package name */
    public int f3563j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f3564k;

    /* renamed from: l, reason: collision with root package name */
    public int f3565l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f3566m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList<String> f3567n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList<String> f3568o;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f3555a = new ArrayList<>();
    public boolean h = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f3569p = false;

    /* compiled from: FragmentTransaction.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public int f3570a;

        /* renamed from: b, reason: collision with root package name */
        public Fragment f3571b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f3572c;

        /* renamed from: d, reason: collision with root package name */
        public int f3573d;

        /* renamed from: e, reason: collision with root package name */
        public int f3574e;

        /* renamed from: f, reason: collision with root package name */
        public int f3575f;

        /* renamed from: g, reason: collision with root package name */
        public int f3576g;
        public k.b h;

        /* renamed from: i, reason: collision with root package name */
        public k.b f3577i;

        public a() {
        }

        public a(int i10, Fragment fragment) {
            this.f3570a = i10;
            this.f3571b = fragment;
            this.f3572c = false;
            k.b bVar = k.b.RESUMED;
            this.h = bVar;
            this.f3577i = bVar;
        }

        public a(int i10, Fragment fragment, int i11) {
            this.f3570a = i10;
            this.f3571b = fragment;
            this.f3572c = true;
            k.b bVar = k.b.RESUMED;
            this.h = bVar;
            this.f3577i = bVar;
        }

        public a(@NonNull Fragment fragment, k.b bVar) {
            this.f3570a = 10;
            this.f3571b = fragment;
            this.f3572c = false;
            this.h = fragment.V;
            this.f3577i = bVar;
        }
    }

    public final void b(a aVar) {
        this.f3555a.add(aVar);
        aVar.f3573d = this.f3556b;
        aVar.f3574e = this.f3557c;
        aVar.f3575f = this.f3558d;
        aVar.f3576g = this.f3559e;
    }

    @NonNull
    public final void c(String str) {
        if (this.h) {
            this.f3561g = true;
            this.f3562i = str;
            return;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    public abstract void d(int i10, Fragment fragment, String str, int i11);

    @NonNull
    public final void e(int i10, @NonNull Fragment fragment, String str) {
        if (i10 != 0) {
            d(i10, fragment, str, 2);
            return;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }
}
