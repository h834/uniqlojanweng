package x1;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.p0;
import androidx.lifecycle.r;
import androidx.lifecycle.r0;
import androidx.lifecycle.t0;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import db.f;
import db.u;
import java.io.PrintWriter;
import mp.t;
import w.i;
import x1.a;
import y1.a;
import y1.b;

/* compiled from: LoaderManagerImpl.java */
/* loaded from: classes.dex */
public final class b extends x1.a {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final r f35052a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final c f35053b;

    /* compiled from: LoaderManagerImpl.java */
    /* loaded from: classes.dex */
    public static class a<D> extends x<D> implements b.a<D> {

        /* renamed from: n, reason: collision with root package name */
        @NonNull
        public final y1.b<D> f35056n;

        /* renamed from: o, reason: collision with root package name */
        public r f35057o;

        /* renamed from: p, reason: collision with root package name */
        public C0506b<D> f35058p;

        /* renamed from: l, reason: collision with root package name */
        public final int f35054l = 0;

        /* renamed from: m, reason: collision with root package name */
        public final Bundle f35055m = null;

        /* renamed from: q, reason: collision with root package name */
        public y1.b<D> f35059q = null;

        public a(@NonNull f fVar) {
            this.f35056n = fVar;
            if (fVar.f36457b == null) {
                fVar.f36457b = this;
                fVar.f36456a = 0;
                return;
            }
            throw new IllegalStateException("There is already a listener registered");
        }

        @Override // androidx.lifecycle.w
        public final void e() {
            y1.b<D> bVar = this.f35056n;
            bVar.f36458c = true;
            bVar.f36460e = false;
            bVar.f36459d = false;
            f fVar = (f) bVar;
            fVar.f11919j.drainPermits();
            fVar.a();
            fVar.h = new a.RunnableC0523a();
            fVar.b();
        }

        @Override // androidx.lifecycle.w
        public final void f() {
            this.f35056n.f36458c = false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.w
        public final void g(@NonNull y<? super D> yVar) {
            super.g(yVar);
            this.f35057o = null;
            this.f35058p = null;
        }

        @Override // androidx.lifecycle.x, androidx.lifecycle.w
        public final void h(D d5) {
            super.h(d5);
            y1.b<D> bVar = this.f35059q;
            if (bVar != null) {
                bVar.f36460e = true;
                bVar.f36458c = false;
                bVar.f36459d = false;
                bVar.f36461f = false;
                this.f35059q = null;
            }
        }

        public final void j() {
            r rVar = this.f35057o;
            C0506b<D> c0506b = this.f35058p;
            if (rVar != null && c0506b != null) {
                super.g(c0506b);
                d(rVar, c0506b);
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f35054l);
            sb2.append(" : ");
            t.e(this.f35056n, sb2);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: x1.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0506b<D> implements y<D> {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final a.InterfaceC0505a<D> f35060a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f35061b = false;

        public C0506b(@NonNull y1.b bVar, @NonNull u uVar) {
            this.f35060a = uVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.y
        public final void b(D d5) {
            u uVar = (u) this.f35060a;
            uVar.getClass();
            SignInHubActivity signInHubActivity = uVar.f11928a;
            signInHubActivity.setResult(signInHubActivity.f8477d, signInHubActivity.f8478e);
            signInHubActivity.finish();
            this.f35061b = true;
        }

        public final String toString() {
            return this.f35060a.toString();
        }
    }

    /* compiled from: LoaderManagerImpl.java */
    /* loaded from: classes.dex */
    public static class c extends p0 {

        /* renamed from: f, reason: collision with root package name */
        public static final a f35062f = new a();

        /* renamed from: d, reason: collision with root package name */
        public final i<a> f35063d = new i<>();

        /* renamed from: e, reason: collision with root package name */
        public boolean f35064e = false;

        /* compiled from: LoaderManagerImpl.java */
        /* loaded from: classes.dex */
        public static class a implements r0.b {
            @Override // androidx.lifecycle.r0.b
            @NonNull
            public final <T extends p0> T a(@NonNull Class<T> cls) {
                return new c();
            }
        }

        @Override // androidx.lifecycle.p0
        public final void r() {
            i<a> iVar = this.f35063d;
            int i10 = iVar.f33704c;
            for (int i11 = 0; i11 < i10; i11++) {
                a aVar = (a) iVar.f33703b[i11];
                y1.b<D> bVar = aVar.f35056n;
                bVar.a();
                bVar.f36459d = true;
                C0506b<D> c0506b = aVar.f35058p;
                if (c0506b != 0) {
                    aVar.g(c0506b);
                    if (c0506b.f35061b) {
                        c0506b.f35060a.getClass();
                    }
                }
                Object obj = bVar.f36457b;
                if (obj != null) {
                    if (obj == aVar) {
                        bVar.f36457b = null;
                        bVar.f36460e = true;
                        bVar.f36458c = false;
                        bVar.f36459d = false;
                        bVar.f36461f = false;
                    } else {
                        throw new IllegalArgumentException("Attempting to unregister the wrong listener");
                    }
                } else {
                    throw new IllegalStateException("No listener register");
                }
            }
            int i12 = iVar.f33704c;
            Object[] objArr = iVar.f33703b;
            for (int i13 = 0; i13 < i12; i13++) {
                objArr[i13] = null;
            }
            iVar.f33704c = 0;
        }
    }

    public b(@NonNull r rVar, @NonNull t0 t0Var) {
        this.f35052a = rVar;
        this.f35053b = (c) new r0(t0Var, c.f35062f).a(c.class);
    }

    @Deprecated
    public final void b(String str, PrintWriter printWriter) {
        boolean z10;
        c cVar = this.f35053b;
        if (cVar.f35063d.f33704c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            int i10 = 0;
            while (true) {
                i<a> iVar = cVar.f35063d;
                if (i10 < iVar.f33704c) {
                    a aVar = (a) iVar.f33703b[i10];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(cVar.f35063d.f33702a[i10]);
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    printWriter.print(str2);
                    printWriter.print("mId=");
                    printWriter.print(aVar.f35054l);
                    printWriter.print(" mArgs=");
                    printWriter.println(aVar.f35055m);
                    printWriter.print(str2);
                    printWriter.print("mLoader=");
                    printWriter.println(aVar.f35056n);
                    Object obj = aVar.f35056n;
                    String h = a0.f.h(str2, "  ");
                    y1.a aVar2 = (y1.a) obj;
                    aVar2.getClass();
                    printWriter.print(h);
                    printWriter.print("mId=");
                    printWriter.print(aVar2.f36456a);
                    printWriter.print(" mListener=");
                    printWriter.println(aVar2.f36457b);
                    if (aVar2.f36458c || aVar2.f36461f) {
                        printWriter.print(h);
                        printWriter.print("mStarted=");
                        printWriter.print(aVar2.f36458c);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(aVar2.f36461f);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (aVar2.f36459d || aVar2.f36460e) {
                        printWriter.print(h);
                        printWriter.print("mAbandoned=");
                        printWriter.print(aVar2.f36459d);
                        printWriter.print(" mReset=");
                        printWriter.println(aVar2.f36460e);
                    }
                    if (aVar2.h != null) {
                        printWriter.print(h);
                        printWriter.print("mTask=");
                        printWriter.print(aVar2.h);
                        printWriter.print(" waiting=");
                        aVar2.h.getClass();
                        printWriter.println(false);
                    }
                    if (aVar2.f36453i != null) {
                        printWriter.print(h);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(aVar2.f36453i);
                        printWriter.print(" waiting=");
                        aVar2.f36453i.getClass();
                        printWriter.println(false);
                    }
                    if (aVar.f35058p != null) {
                        printWriter.print(str2);
                        printWriter.print("mCallbacks=");
                        printWriter.println(aVar.f35058p);
                        C0506b<D> c0506b = aVar.f35058p;
                        c0506b.getClass();
                        printWriter.print(str2 + "  ");
                        printWriter.print("mDeliveredData=");
                        printWriter.println(c0506b.f35061b);
                    }
                    printWriter.print(str2);
                    printWriter.print("mData=");
                    Object obj2 = aVar.f35056n;
                    Object obj3 = aVar.f3780e;
                    if (obj3 == w.f3775k) {
                        obj3 = null;
                    }
                    obj2.getClass();
                    StringBuilder sb2 = new StringBuilder(64);
                    t.e(obj3, sb2);
                    sb2.append("}");
                    printWriter.println(sb2.toString());
                    printWriter.print(str2);
                    printWriter.print("mStarted=");
                    if (aVar.f3778c > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    printWriter.println(z10);
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        t.e(this.f35052a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}
