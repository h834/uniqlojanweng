package np;

import java.net.SocketAddress;
import java.util.List;
import java.util.concurrent.TimeUnit;
import np.c1;

/* compiled from: InternalSubchannel.java */
/* loaded from: classes2.dex */
public final class f1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f24823a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f24824b;

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c1 c1Var = f1.this.f24824b;
            y1 y1Var = c1Var.f24694s;
            c1Var.f24693r = null;
            c1Var.f24694s = null;
            y1Var.h(mp.l0.f23508n.h("InternalSubchannel closed transport due to address change"));
        }
    }

    public f1(c1 c1Var, List list) {
        this.f24824b = c1Var;
        this.f24823a = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00a8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        y1 y1Var;
        c1.d dVar = this.f24824b.f24688m;
        SocketAddress socketAddress = dVar.f24707a.get(dVar.f24708b).f17204a.get(dVar.f24709c);
        c1.d dVar2 = this.f24824b.f24688m;
        dVar2.f24707a = this.f24823a;
        dVar2.a();
        this.f24824b.f24689n = this.f24823a;
        if (this.f24824b.f24698x.f23515a == mp.l.READY || this.f24824b.f24698x.f23515a == mp.l.CONNECTING) {
            c1.d dVar3 = this.f24824b.f24688m;
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 < dVar3.f24707a.size()) {
                    int indexOf = dVar3.f24707a.get(i10).f17204a.indexOf(socketAddress);
                    if (indexOf == -1) {
                        i10++;
                    } else {
                        dVar3.f24708b = i10;
                        dVar3.f24709c = indexOf;
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z10) {
                if (this.f24824b.f24698x.f23515a == mp.l.READY) {
                    y1Var = this.f24824b.f24697w;
                    this.f24824b.f24697w = null;
                    this.f24824b.f24688m.a();
                    c1.b(this.f24824b, mp.l.IDLE);
                    if (y1Var == null) {
                        c1 c1Var = this.f24824b;
                        if (c1Var.f24693r != null) {
                            c1Var.f24694s.h(mp.l0.f23508n.h("InternalSubchannel closed transport early due to address change"));
                            this.f24824b.f24693r.a();
                            c1 c1Var2 = this.f24824b;
                            c1Var2.f24693r = null;
                            c1Var2.f24694s = null;
                        }
                        c1 c1Var3 = this.f24824b;
                        c1Var3.f24694s = y1Var;
                        c1Var3.f24693r = c1Var3.f24687l.c(c1Var3.f24683g, new a(), 5L, TimeUnit.SECONDS);
                        return;
                    }
                    return;
                }
                this.f24824b.f24696v.h(mp.l0.f23508n.h("InternalSubchannel closed pending transport due to address change"));
                c1 c1Var4 = this.f24824b;
                c1Var4.f24696v = null;
                c1Var4.f24688m.a();
                c1.i(this.f24824b);
            }
        }
        y1Var = null;
        if (y1Var == null) {
        }
    }
}
