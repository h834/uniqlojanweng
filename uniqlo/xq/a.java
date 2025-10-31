package xq;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Objects;
import nr.e;
import nr.g;

/* compiled from: CompositeDisposable.java */
/* loaded from: classes2.dex */
public final class a implements b, c {

    /* renamed from: a, reason: collision with root package name */
    public g<b> f36364a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f36365b;

    public static void e(g gVar) {
        if (gVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : gVar.f25519d) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() == 1) {
                throw e.c((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[Catch: all -> 0x004f, DONT_GENERATE, TryCatch #0 {, blocks: (B:7:0x000c, B:9:0x0010, B:11:0x0012, B:13:0x0016, B:19:0x004b, B:21:0x002c, B:23:0x0032, B:25:0x0036, B:27:0x003e, B:30:0x0044, B:33:0x004d), top: B:6:0x000c }] */
    @Override // xq.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(b bVar) {
        b bVar2;
        boolean z10;
        Objects.requireNonNull(bVar, "disposable is null");
        if (this.f36365b) {
            return false;
        }
        synchronized (this) {
            if (this.f36365b) {
                return false;
            }
            g<b> gVar = this.f36364a;
            if (gVar != null) {
                b[] bVarArr = gVar.f25519d;
                int i10 = gVar.f25516a;
                int hashCode = bVar.hashCode() * (-1640531527);
                int i11 = (hashCode ^ (hashCode >>> 16)) & i10;
                b bVar3 = bVarArr[i11];
                if (bVar3 != null) {
                    if (bVar3.equals(bVar)) {
                        gVar.b(i11, i10, bVarArr);
                        z10 = true;
                        if (z10) {
                            return true;
                        }
                    }
                    do {
                        i11 = (i11 + 1) & i10;
                        bVar2 = bVarArr[i11];
                        if (bVar2 == null) {
                        }
                    } while (!bVar2.equals(bVar));
                    gVar.b(i11, i10, bVarArr);
                    z10 = true;
                    if (z10) {
                    }
                }
                z10 = false;
                if (z10) {
                }
            }
            return false;
        }
    }

    @Override // xq.c
    public final boolean b(b bVar) {
        Objects.requireNonNull(bVar, "disposable is null");
        if (!this.f36365b) {
            synchronized (this) {
                if (!this.f36365b) {
                    g<b> gVar = this.f36364a;
                    if (gVar == null) {
                        gVar = new g<>();
                        this.f36364a = gVar;
                    }
                    gVar.a(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // xq.c
    public final boolean c(b bVar) {
        if (a(bVar)) {
            bVar.dispose();
            return true;
        }
        return false;
    }

    public final void d() {
        if (this.f36365b) {
            return;
        }
        synchronized (this) {
            if (this.f36365b) {
                return;
            }
            g<b> gVar = this.f36364a;
            this.f36364a = null;
            e(gVar);
        }
    }

    @Override // xq.b
    public final void dispose() {
        if (this.f36365b) {
            return;
        }
        synchronized (this) {
            if (this.f36365b) {
                return;
            }
            this.f36365b = true;
            g<b> gVar = this.f36364a;
            this.f36364a = null;
            e(gVar);
        }
    }
}
