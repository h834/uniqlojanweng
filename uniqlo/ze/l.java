package ze;

import androidx.appcompat.widget.d1;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: UserMetadata.java */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final g f38356a;

    /* renamed from: b, reason: collision with root package name */
    public final ye.f f38357b;

    /* renamed from: c, reason: collision with root package name */
    public String f38358c;

    /* renamed from: d, reason: collision with root package name */
    public final a f38359d = new a(false);

    /* renamed from: e, reason: collision with root package name */
    public final a f38360e = new a(true);

    /* renamed from: f, reason: collision with root package name */
    public final k f38361f = new k();

    /* renamed from: g, reason: collision with root package name */
    public final AtomicMarkableReference<String> f38362g = new AtomicMarkableReference<>(null, false);

    /* compiled from: UserMetadata.java */
    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicMarkableReference<d> f38363a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicReference<Runnable> f38364b = new AtomicReference<>(null);

        /* renamed from: c, reason: collision with root package name */
        public final boolean f38365c;

        public a(boolean z10) {
            int i10;
            this.f38365c = z10;
            if (z10) {
                i10 = 8192;
            } else {
                i10 = 1024;
            }
            this.f38363a = new AtomicMarkableReference<>(new d(i10), false);
        }

        public final boolean a(String str, String str2) {
            synchronized (this) {
                boolean b9 = this.f38363a.getReference().b(str, str2);
                boolean z10 = false;
                if (!b9) {
                    return false;
                }
                AtomicMarkableReference<d> atomicMarkableReference = this.f38363a;
                atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                d1 d1Var = new d1(this, 18);
                AtomicReference<Runnable> atomicReference = this.f38364b;
                while (true) {
                    if (atomicReference.compareAndSet(null, d1Var)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                if (z10) {
                    l.this.f38357b.f37514b.a(d1Var);
                }
                return true;
            }
        }
    }

    public l(String str, df.d dVar, ye.f fVar) {
        this.f38358c = str;
        this.f38356a = new g(dVar);
        this.f38357b = fVar;
    }
}
