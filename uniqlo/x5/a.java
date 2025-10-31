package x5;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import mp.t;

/* compiled from: BaseKeyframeAnimation.java */
/* loaded from: classes.dex */
public abstract class a<K, A> {

    /* renamed from: c, reason: collision with root package name */
    public final c<K> f35135c;

    /* renamed from: e, reason: collision with root package name */
    public h6.c f35137e;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f35133a = new ArrayList(1);

    /* renamed from: b, reason: collision with root package name */
    public boolean f35134b = false;

    /* renamed from: d, reason: collision with root package name */
    public float f35136d = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public A f35138f = null;

    /* renamed from: g, reason: collision with root package name */
    public float f35139g = -1.0f;
    public float h = -1.0f;

    /* compiled from: BaseKeyframeAnimation.java */
    /* renamed from: x5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0510a {
        void a();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public static final class b<T> implements c<T> {
        @Override // x5.a.c
        public final boolean a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // x5.a.c
        public final h6.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // x5.a.c
        public final boolean c(float f10) {
            return false;
        }

        @Override // x5.a.c
        public final float d() {
            return 1.0f;
        }

        @Override // x5.a.c
        public final float e() {
            return 0.0f;
        }

        @Override // x5.a.c
        public final boolean isEmpty() {
            return true;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public interface c<T> {
        boolean a(float f10);

        h6.a<T> b();

        boolean c(float f10);

        float d();

        float e();

        boolean isEmpty();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public static final class d<T> implements c<T> {

        /* renamed from: a, reason: collision with root package name */
        public final List<? extends h6.a<T>> f35140a;

        /* renamed from: c, reason: collision with root package name */
        public h6.a<T> f35142c = null;

        /* renamed from: d, reason: collision with root package name */
        public float f35143d = -1.0f;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public h6.a<T> f35141b = f(0.0f);

        public d(List<? extends h6.a<T>> list) {
            this.f35140a = list;
        }

        @Override // x5.a.c
        public final boolean a(float f10) {
            h6.a<T> aVar = this.f35142c;
            h6.a<T> aVar2 = this.f35141b;
            if (aVar == aVar2 && this.f35143d == f10) {
                return true;
            }
            this.f35142c = aVar2;
            this.f35143d = f10;
            return false;
        }

        @Override // x5.a.c
        @NonNull
        public final h6.a<T> b() {
            return this.f35141b;
        }

        @Override // x5.a.c
        public final boolean c(float f10) {
            boolean z10;
            h6.a<T> aVar = this.f35141b;
            if (f10 >= aVar.b() && f10 < aVar.a()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return !this.f35141b.c();
            }
            this.f35141b = f(f10);
            return true;
        }

        @Override // x5.a.c
        public final float d() {
            return this.f35140a.get(r0.size() - 1).a();
        }

        @Override // x5.a.c
        public final float e() {
            return this.f35140a.get(0).b();
        }

        public final h6.a<T> f(float f10) {
            List<? extends h6.a<T>> list = this.f35140a;
            h6.a<T> aVar = list.get(list.size() - 1);
            if (f10 >= aVar.b()) {
                return aVar;
            }
            int size = list.size() - 2;
            while (true) {
                boolean z10 = false;
                if (size >= 1) {
                    h6.a<T> aVar2 = list.get(size);
                    if (this.f35141b != aVar2) {
                        if (f10 >= aVar2.b() && f10 < aVar2.a()) {
                            z10 = true;
                        }
                        if (z10) {
                            return aVar2;
                        }
                    }
                    size--;
                } else {
                    return list.get(0);
                }
            }
        }

        @Override // x5.a.c
        public final boolean isEmpty() {
            return false;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public static final class e<T> implements c<T> {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final h6.a<T> f35144a;

        /* renamed from: b, reason: collision with root package name */
        public float f35145b = -1.0f;

        public e(List<? extends h6.a<T>> list) {
            this.f35144a = list.get(0);
        }

        @Override // x5.a.c
        public final boolean a(float f10) {
            if (this.f35145b == f10) {
                return true;
            }
            this.f35145b = f10;
            return false;
        }

        @Override // x5.a.c
        public final h6.a<T> b() {
            return this.f35144a;
        }

        @Override // x5.a.c
        public final boolean c(float f10) {
            return !this.f35144a.c();
        }

        @Override // x5.a.c
        public final float d() {
            return this.f35144a.a();
        }

        @Override // x5.a.c
        public final float e() {
            return this.f35144a.b();
        }

        @Override // x5.a.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public a(List<? extends h6.a<K>> list) {
        c dVar;
        c cVar;
        if (list.isEmpty()) {
            cVar = new b();
        } else {
            if (list.size() == 1) {
                dVar = new e(list);
            } else {
                dVar = new d(list);
            }
            cVar = dVar;
        }
        this.f35135c = cVar;
    }

    public final void a(InterfaceC0510a interfaceC0510a) {
        this.f35133a.add(interfaceC0510a);
    }

    public final h6.a<K> b() {
        h6.a<K> b9 = this.f35135c.b();
        t.p();
        return b9;
    }

    public float c() {
        if (this.h == -1.0f) {
            this.h = this.f35135c.d();
        }
        return this.h;
    }

    public final float d() {
        h6.a<K> b9 = b();
        if (b9.c()) {
            return 0.0f;
        }
        return b9.f15575d.getInterpolation(e());
    }

    public final float e() {
        if (this.f35134b) {
            return 0.0f;
        }
        h6.a<K> b9 = b();
        if (b9.c()) {
            return 0.0f;
        }
        return (this.f35136d - b9.b()) / (b9.a() - b9.b());
    }

    public A f() {
        float d5 = d();
        if (this.f35137e == null && this.f35135c.a(d5)) {
            return this.f35138f;
        }
        A g4 = g(b(), d5);
        this.f35138f = g4;
        return g4;
    }

    public abstract A g(h6.a<K> aVar, float f10);

    public void h() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f35133a;
            if (i10 < arrayList.size()) {
                ((InterfaceC0510a) arrayList.get(i10)).a();
                i10++;
            } else {
                return;
            }
        }
    }

    public void i(float f10) {
        c<K> cVar = this.f35135c;
        if (cVar.isEmpty()) {
            return;
        }
        if (this.f35139g == -1.0f) {
            this.f35139g = cVar.e();
        }
        float f11 = this.f35139g;
        if (f10 < f11) {
            if (f11 == -1.0f) {
                this.f35139g = cVar.e();
            }
            f10 = this.f35139g;
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.f35136d) {
            return;
        }
        this.f35136d = f10;
        if (cVar.c(f10)) {
            h();
        }
    }

    public final void j(h6.c cVar) {
        h6.c cVar2 = this.f35137e;
        if (cVar2 != null) {
            cVar2.f15588b = null;
        }
        this.f35137e = cVar;
        if (cVar != null) {
            cVar.f15588b = this;
        }
    }
}
