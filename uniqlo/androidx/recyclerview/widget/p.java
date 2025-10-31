package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import r0.l;

/* compiled from: GapWorker.java */
/* loaded from: classes.dex */
public final class p implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadLocal<p> f5797e = new ThreadLocal<>();

    /* renamed from: f, reason: collision with root package name */
    public static final a f5798f = new a();

    /* renamed from: b, reason: collision with root package name */
    public long f5800b;

    /* renamed from: c, reason: collision with root package name */
    public long f5801c;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<RecyclerView> f5799a = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList<c> f5802d = new ArrayList<>();

    /* compiled from: GapWorker.java */
    /* loaded from: classes.dex */
    public class a implements Comparator<c> {
        /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
        
            return 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
        
            if (r0 != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
        
            if (r0 == null) goto L13;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int compare(c cVar, c cVar2) {
            boolean z10;
            boolean z11;
            c cVar3 = cVar;
            c cVar4 = cVar2;
            RecyclerView recyclerView = cVar3.f5810d;
            if (recyclerView == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (cVar4.f5810d == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 == z11) {
                boolean z12 = cVar3.f5807a;
                if (z12 == cVar4.f5807a) {
                    int i10 = cVar4.f5808b - cVar3.f5808b;
                    if (i10 != 0) {
                        return i10;
                    }
                    int i11 = cVar3.f5809c - cVar4.f5809c;
                    if (i11 == 0) {
                        return 0;
                    }
                    return i11;
                }
            }
        }
    }

    /* compiled from: GapWorker.java */
    /* loaded from: classes.dex */
    public static class b implements RecyclerView.n.c {

        /* renamed from: a, reason: collision with root package name */
        public int f5803a;

        /* renamed from: b, reason: collision with root package name */
        public int f5804b;

        /* renamed from: c, reason: collision with root package name */
        public int[] f5805c;

        /* renamed from: d, reason: collision with root package name */
        public int f5806d;

        public final void a(int i10, int i11) {
            if (i10 >= 0) {
                if (i11 >= 0) {
                    int i12 = this.f5806d * 2;
                    int[] iArr = this.f5805c;
                    if (iArr == null) {
                        int[] iArr2 = new int[4];
                        this.f5805c = iArr2;
                        Arrays.fill(iArr2, -1);
                    } else if (i12 >= iArr.length) {
                        int[] iArr3 = new int[i12 * 2];
                        this.f5805c = iArr3;
                        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    }
                    int[] iArr4 = this.f5805c;
                    iArr4[i12] = i10;
                    iArr4[i12 + 1] = i11;
                    this.f5806d++;
                    return;
                }
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }

        public final void b(RecyclerView recyclerView, boolean z10) {
            boolean z11 = false;
            this.f5806d = 0;
            int[] iArr = this.f5805c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.n nVar = recyclerView.u;
            if (recyclerView.f5494t != null && nVar != null && nVar.f5570q) {
                if (z10) {
                    if (!recyclerView.f5472d.g()) {
                        nVar.t(recyclerView.f5494t.m(), this);
                    }
                } else {
                    if (!recyclerView.C || recyclerView.L || recyclerView.f5472d.g()) {
                        z11 = true;
                    }
                    if (!z11) {
                        nVar.s(this.f5803a, this.f5804b, recyclerView.f5487p0, this);
                    }
                }
                int i10 = this.f5806d;
                if (i10 > nVar.f5571r) {
                    nVar.f5571r = i10;
                    nVar.f5572s = z10;
                    recyclerView.f5468b.l();
                }
            }
        }
    }

    /* compiled from: GapWorker.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public boolean f5807a;

        /* renamed from: b, reason: collision with root package name */
        public int f5808b;

        /* renamed from: c, reason: collision with root package name */
        public int f5809c;

        /* renamed from: d, reason: collision with root package name */
        public RecyclerView f5810d;

        /* renamed from: e, reason: collision with root package name */
        public int f5811e;
    }

    public static RecyclerView.d0 c(RecyclerView recyclerView, int i10, long j10) {
        boolean z10;
        int h = recyclerView.f5474e.h();
        int i11 = 0;
        while (true) {
            if (i11 < h) {
                RecyclerView.d0 M = RecyclerView.M(recyclerView.f5474e.g(i11));
                if (M.f5533c == i10 && !M.h()) {
                    z10 = true;
                    break;
                }
                i11++;
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            return null;
        }
        RecyclerView.u uVar = recyclerView.f5468b;
        try {
            recyclerView.T();
            RecyclerView.d0 j11 = uVar.j(i10, j10);
            if (j11 != null) {
                if (j11.g() && !j11.h()) {
                    uVar.g(j11.f5531a);
                } else {
                    uVar.a(j11, false);
                }
            }
            return j11;
        } finally {
            recyclerView.U(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f5800b == 0) {
            this.f5800b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.f5485o0;
        bVar.f5803a = i10;
        bVar.f5804b = i11;
    }

    public final void b(long j10) {
        c cVar;
        RecyclerView recyclerView;
        long j11;
        RecyclerView recyclerView2;
        c cVar2;
        boolean z10;
        ArrayList<RecyclerView> arrayList = this.f5799a;
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView3 = arrayList.get(i11);
            if (recyclerView3.getWindowVisibility() == 0) {
                b bVar = recyclerView3.f5485o0;
                bVar.b(recyclerView3, false);
                i10 += bVar.f5806d;
            }
        }
        ArrayList<c> arrayList2 = this.f5802d;
        arrayList2.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView4 = arrayList.get(i13);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar2 = recyclerView4.f5485o0;
                int abs = Math.abs(bVar2.f5804b) + Math.abs(bVar2.f5803a);
                for (int i14 = 0; i14 < bVar2.f5806d * 2; i14 += 2) {
                    if (i12 >= arrayList2.size()) {
                        cVar2 = new c();
                        arrayList2.add(cVar2);
                    } else {
                        cVar2 = arrayList2.get(i12);
                    }
                    int[] iArr = bVar2.f5805c;
                    int i15 = iArr[i14 + 1];
                    if (i15 <= abs) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    cVar2.f5807a = z10;
                    cVar2.f5808b = abs;
                    cVar2.f5809c = i15;
                    cVar2.f5810d = recyclerView4;
                    cVar2.f5811e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(arrayList2, f5798f);
        for (int i16 = 0; i16 < arrayList2.size() && (recyclerView = (cVar = arrayList2.get(i16)).f5810d) != null; i16++) {
            if (cVar.f5807a) {
                j11 = Long.MAX_VALUE;
            } else {
                j11 = j10;
            }
            RecyclerView.d0 c10 = c(recyclerView, cVar.f5811e, j11);
            if (c10 != null && c10.f5532b != null && c10.g() && !c10.h() && (recyclerView2 = c10.f5532b.get()) != null) {
                if (recyclerView2.L && recyclerView2.f5474e.h() != 0) {
                    RecyclerView.k kVar = recyclerView2.U;
                    if (kVar != null) {
                        kVar.e();
                    }
                    RecyclerView.n nVar = recyclerView2.u;
                    RecyclerView.u uVar = recyclerView2.f5468b;
                    if (nVar != null) {
                        nVar.u0(uVar);
                        recyclerView2.u.v0(uVar);
                    }
                    uVar.f5592a.clear();
                    uVar.e();
                }
                b bVar3 = recyclerView2.f5485o0;
                bVar3.b(recyclerView2, true);
                if (bVar3.f5806d != 0) {
                    try {
                        int i17 = r0.l.f28965a;
                        l.a.a("RV Nested Prefetch");
                        RecyclerView.a0 a0Var = recyclerView2.f5487p0;
                        RecyclerView.f fVar = recyclerView2.f5494t;
                        a0Var.f5511d = 1;
                        a0Var.f5512e = fVar.m();
                        a0Var.f5514g = false;
                        a0Var.h = false;
                        a0Var.f5515i = false;
                        for (int i18 = 0; i18 < bVar3.f5806d * 2; i18 += 2) {
                            c(recyclerView2, bVar3.f5805c[i18], j10);
                        }
                        l.a.b();
                        cVar.f5807a = false;
                        cVar.f5808b = 0;
                        cVar.f5809c = 0;
                        cVar.f5810d = null;
                        cVar.f5811e = 0;
                    } catch (Throwable th2) {
                        int i19 = r0.l.f28965a;
                        l.a.b();
                        throw th2;
                    }
                }
            }
            cVar.f5807a = false;
            cVar.f5808b = 0;
            cVar.f5809c = 0;
            cVar.f5810d = null;
            cVar.f5811e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i10 = r0.l.f28965a;
            l.a.a("RV Prefetch");
            ArrayList<RecyclerView> arrayList = this.f5799a;
            if (arrayList.isEmpty()) {
                this.f5800b = 0L;
                l.a.b();
                return;
            }
            int size = arrayList.size();
            long j10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                RecyclerView recyclerView = arrayList.get(i11);
                if (recyclerView.getWindowVisibility() == 0) {
                    j10 = Math.max(recyclerView.getDrawingTime(), j10);
                }
            }
            if (j10 == 0) {
                this.f5800b = 0L;
                l.a.b();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(j10) + this.f5801c);
                this.f5800b = 0L;
                l.a.b();
            }
        } catch (Throwable th2) {
            this.f5800b = 0L;
            int i12 = r0.l.f28965a;
            l.a.b();
            throw th2;
        }
    }
}
