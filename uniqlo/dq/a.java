package dq;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import tq.e;
import tq.g;

/* compiled from: CompositeDisposable.java */
/* loaded from: classes2.dex */
public final class a implements b, gq.a {

    /* renamed from: a, reason: collision with root package name */
    public g<b> f12246a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f12247b;

    @Override // gq.a
    public final boolean a(b bVar) {
        if (!this.f12247b) {
            synchronized (this) {
                if (!this.f12247b) {
                    g<b> gVar = this.f12246a;
                    if (gVar == null) {
                        gVar = new g<>();
                        this.f12246a = gVar;
                    }
                    gVar.a(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // gq.a
    public final boolean b(b bVar) {
        if (c(bVar)) {
            bVar.dispose();
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a A[Catch: all -> 0x004e, DONT_GENERATE, TryCatch #0 {, blocks: (B:9:0x000b, B:11:0x000f, B:13:0x0011, B:15:0x0015, B:21:0x004a, B:23:0x002b, B:25:0x0031, B:27:0x0035, B:29:0x003d, B:32:0x0043, B:35:0x004c), top: B:8:0x000b }] */
    @Override // gq.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(b bVar) {
        b bVar2;
        boolean z10;
        if (bVar != null) {
            if (this.f12247b) {
                return false;
            }
            synchronized (this) {
                if (this.f12247b) {
                    return false;
                }
                g<b> gVar = this.f12246a;
                if (gVar != null) {
                    b[] bVarArr = gVar.f31920d;
                    int i10 = gVar.f31917a;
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
        throw new NullPointerException("Disposable item is null");
    }

    @Override // dq.b
    public final void dispose() {
        if (this.f12247b) {
            return;
        }
        synchronized (this) {
            if (this.f12247b) {
                return;
            }
            this.f12247b = true;
            g<b> gVar = this.f12246a;
            ArrayList arrayList = null;
            this.f12246a = null;
            if (gVar != null) {
                for (b bVar : gVar.f31920d) {
                    if (bVar instanceof b) {
                        try {
                            bVar.dispose();
                        } catch (Throwable th2) {
                            a7.g.P(th2);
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
        }
    }
}
