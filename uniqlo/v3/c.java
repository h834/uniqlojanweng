package v3;

import d2.y;
import g2.e;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import u3.e;
import u3.f;
import u3.g;

/* compiled from: CeaDecoder.java */
/* loaded from: classes.dex */
public abstract class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque<a> f33034a = new ArrayDeque<>();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque<g> f33035b;

    /* renamed from: c, reason: collision with root package name */
    public final PriorityQueue<a> f33036c;

    /* renamed from: d, reason: collision with root package name */
    public a f33037d;

    /* renamed from: e, reason: collision with root package name */
    public long f33038e;

    /* renamed from: f, reason: collision with root package name */
    public long f33039f;

    /* compiled from: CeaDecoder.java */
    /* loaded from: classes.dex */
    public static final class a extends f implements Comparable<a> {

        /* renamed from: r, reason: collision with root package name */
        public long f33040r;

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            if (l(4) != aVar2.l(4)) {
                if (l(4)) {
                    return 1;
                }
            } else {
                long j10 = this.f4392e - aVar2.f4392e;
                if (j10 == 0) {
                    j10 = this.f33040r - aVar2.f33040r;
                    if (j10 == 0) {
                        return 0;
                    }
                }
                if (j10 > 0) {
                    return 1;
                }
            }
            return -1;
        }
    }

    /* compiled from: CeaDecoder.java */
    /* loaded from: classes.dex */
    public static final class b extends g {

        /* renamed from: e, reason: collision with root package name */
        public final e.a<b> f33041e;

        public b(a1.c cVar) {
            this.f33041e = cVar;
        }

        @Override // g2.e
        public final void n() {
            c cVar = (c) ((a1.c) this.f33041e).f125b;
            cVar.getClass();
            this.f14546a = 0;
            this.f32043c = null;
            cVar.f33035b.add(this);
        }
    }

    public c() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f33034a.add(new a());
        }
        this.f33035b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f33035b.add(new b(new a1.c(this, 7)));
        }
        this.f33036c = new PriorityQueue<>();
    }

    @Override // g2.d
    public final void b(f fVar) {
        boolean z10;
        if (fVar == this.f33037d) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        a aVar = (a) fVar;
        if (aVar.m()) {
            aVar.n();
            this.f33034a.add(aVar);
        } else {
            long j10 = this.f33039f;
            this.f33039f = 1 + j10;
            aVar.f33040r = j10;
            this.f33036c.add(aVar);
        }
        this.f33037d = null;
    }

    @Override // u3.e
    public final void c(long j10) {
        this.f33038e = j10;
    }

    @Override // g2.d
    public final f e() {
        boolean z10;
        if (this.f33037d == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        ArrayDeque<a> arrayDeque = this.f33034a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        a pollFirst = arrayDeque.pollFirst();
        this.f33037d = pollFirst;
        return pollFirst;
    }

    public abstract d f();

    @Override // g2.d
    public void flush() {
        ArrayDeque<a> arrayDeque;
        this.f33039f = 0L;
        this.f33038e = 0L;
        while (true) {
            PriorityQueue<a> priorityQueue = this.f33036c;
            boolean isEmpty = priorityQueue.isEmpty();
            arrayDeque = this.f33034a;
            if (isEmpty) {
                break;
            }
            a poll = priorityQueue.poll();
            int i10 = y.f11361a;
            poll.n();
            arrayDeque.add(poll);
        }
        a aVar = this.f33037d;
        if (aVar != null) {
            aVar.n();
            arrayDeque.add(aVar);
            this.f33037d = null;
        }
    }

    public abstract void g(a aVar);

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        return null;
     */
    @Override // g2.d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g d() {
        ArrayDeque<g> arrayDeque = this.f33035b;
        if (!arrayDeque.isEmpty()) {
            while (true) {
                PriorityQueue<a> priorityQueue = this.f33036c;
                if (!priorityQueue.isEmpty()) {
                    a peek = priorityQueue.peek();
                    int i10 = y.f11361a;
                    if (peek.f4392e > this.f33038e) {
                        break;
                    }
                    a poll = priorityQueue.poll();
                    boolean l10 = poll.l(4);
                    ArrayDeque<a> arrayDeque2 = this.f33034a;
                    if (l10) {
                        g pollFirst = arrayDeque.pollFirst();
                        pollFirst.j(4);
                        poll.n();
                        arrayDeque2.add(poll);
                        return pollFirst;
                    }
                    g(poll);
                    if (i()) {
                        d f10 = f();
                        g pollFirst2 = arrayDeque.pollFirst();
                        pollFirst2.o(poll.f4392e, f10, Long.MAX_VALUE);
                        poll.n();
                        arrayDeque2.add(poll);
                        return pollFirst2;
                    }
                    poll.n();
                    arrayDeque2.add(poll);
                } else {
                    break;
                }
            }
        } else {
            return null;
        }
    }

    public abstract boolean i();

    @Override // g2.d
    public void a() {
    }
}
