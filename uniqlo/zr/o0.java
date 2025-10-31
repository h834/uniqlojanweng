package zr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlidingWindow.kt */
@es.e(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", l = {34, 40, 49, 55, 58}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class o0 extends es.i implements Function2<us.g<? super List<Object>>, cs.a<? super Unit>, Object> {

    /* renamed from: b, reason: collision with root package name */
    public Object f39257b;

    /* renamed from: c, reason: collision with root package name */
    public Iterator f39258c;

    /* renamed from: d, reason: collision with root package name */
    public int f39259d;

    /* renamed from: e, reason: collision with root package name */
    public int f39260e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f39261f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f39262i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f39263p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Iterator<Object> f39264q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f39265r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f39266s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(int i10, int i11, Iterator<Object> it, boolean z10, boolean z11, cs.a<? super o0> aVar) {
        super(aVar);
        this.f39262i = i10;
        this.f39263p = i11;
        this.f39264q = it;
        this.f39265r = z10;
        this.f39266s = z11;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        o0 o0Var = new o0(this.f39262i, this.f39263p, this.f39264q, this.f39265r, this.f39266s, aVar);
        o0Var.f39261f = obj;
        return o0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(us.g<? super List<Object>> gVar, cs.a<? super Unit> aVar) {
        return ((o0) create(gVar, aVar)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0092, code lost:
    
        r1.f39261f = r5;
        r1.f39257b = r4;
        r1.f39258c = r3;
        r1.f39259d = r10;
        r1.f39260e = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00a3, code lost:
    
        if (r5.a(r4, r1) != r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00a5, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x018c -> B:12:0x018f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0158 -> B:30:0x015b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x00a3 -> B:67:0x00a6). Please report as a decompilation issue!!! */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        int i10;
        Iterator<Object> it;
        m0 m0Var;
        us.g gVar;
        o0 o0Var;
        ArrayList arrayList;
        us.g gVar2;
        int i11;
        Iterator<Object> it2;
        o0 o0Var2;
        boolean hasNext;
        m0 m0Var2;
        us.g gVar3;
        boolean z10;
        boolean z11;
        Object arrayList2;
        Object[] array;
        Object arrayList3;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i12 = this.f39260e;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            if (i12 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            m0Var2 = (m0) this.f39257b;
                            gVar3 = (us.g) this.f39261f;
                            yr.i.b(obj);
                            o0Var = this;
                            m0Var2.h(o0Var.f39263p);
                            if (m0Var2.f39253e <= o0Var.f39263p) {
                                if (o0Var.f39265r) {
                                    arrayList3 = m0Var2;
                                } else {
                                    arrayList3 = new ArrayList(m0Var2);
                                }
                                o0Var.f39261f = gVar3;
                                o0Var.f39257b = m0Var2;
                                o0Var.f39258c = null;
                                o0Var.f39260e = 4;
                                if (gVar3.a(arrayList3, o0Var) == aVar) {
                                    return aVar;
                                }
                                m0Var2.h(o0Var.f39263p);
                                if (m0Var2.f39253e <= o0Var.f39263p) {
                                    if (!m0Var2.isEmpty()) {
                                        o0Var.f39261f = null;
                                        o0Var.f39257b = null;
                                        o0Var.f39258c = null;
                                        o0Var.f39260e = 5;
                                        if (gVar3.a(m0Var2, o0Var) == aVar) {
                                            return aVar;
                                        }
                                    }
                                    return Unit.f21786a;
                                }
                            }
                        }
                    } else {
                        it = this.f39258c;
                        m0Var = (m0) this.f39257b;
                        gVar = (us.g) this.f39261f;
                        yr.i.b(obj);
                        o0Var = this;
                        m0Var.h(o0Var.f39263p);
                        while (it.hasNext()) {
                            Object next = it.next();
                            int a10 = m0Var.a();
                            int i13 = m0Var.f39251c;
                            if (a10 == i13) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10) {
                                int i14 = m0Var.f39252d;
                                int i15 = m0Var.f39253e;
                                int i16 = (i14 + i15) % i13;
                                Object[] objArr = m0Var.f39250b;
                                objArr[i16] = next;
                                m0Var.f39253e = i15 + 1;
                                int a11 = m0Var.a();
                                int i17 = m0Var.f39251c;
                                if (a11 == i17) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    int i18 = m0Var.f39253e;
                                    int i19 = o0Var.f39262i;
                                    if (i18 < i19) {
                                        int i20 = i17 + (i17 >> 1) + 1;
                                        if (i20 <= i19) {
                                            i19 = i20;
                                        }
                                        if (m0Var.f39252d == 0) {
                                            array = Arrays.copyOf(objArr, i19);
                                            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
                                        } else {
                                            array = m0Var.toArray(new Object[i19]);
                                        }
                                        m0Var = new m0(array, m0Var.f39253e);
                                    } else {
                                        if (o0Var.f39265r) {
                                            arrayList2 = m0Var;
                                        } else {
                                            arrayList2 = new ArrayList(m0Var);
                                        }
                                        o0Var.f39261f = gVar;
                                        o0Var.f39257b = m0Var;
                                        o0Var.f39258c = it;
                                        o0Var.f39260e = 3;
                                        if (gVar.a(arrayList2, o0Var) == aVar) {
                                            return aVar;
                                        }
                                        m0Var.h(o0Var.f39263p);
                                        while (it.hasNext()) {
                                        }
                                    }
                                }
                            } else {
                                throw new IllegalStateException("ring buffer is full");
                            }
                        }
                        if (o0Var.f39266s) {
                            m0Var2 = m0Var;
                            gVar3 = gVar;
                            if (m0Var2.f39253e <= o0Var.f39263p) {
                            }
                        }
                        return Unit.f21786a;
                    }
                }
                yr.i.b(obj);
                return Unit.f21786a;
            }
            int i21 = this.f39259d;
            it2 = this.f39258c;
            arrayList = (ArrayList) this.f39257b;
            gVar2 = (us.g) this.f39261f;
            yr.i.b(obj);
            i10 = i21;
            o0Var2 = this;
            if (o0Var2.f39265r) {
                arrayList.clear();
            } else {
                arrayList = new ArrayList(o0Var2.f39262i);
            }
            i11 = i10;
            while (true) {
                hasNext = it2.hasNext();
                int i22 = o0Var2.f39262i;
                if (!hasNext) {
                    Object next2 = it2.next();
                    if (i11 > 0) {
                        i11--;
                    } else {
                        arrayList.add(next2);
                        if (arrayList.size() == i22) {
                            break;
                        }
                    }
                } else if ((!arrayList.isEmpty()) && (o0Var2.f39266s || arrayList.size() == i22)) {
                    o0Var2.f39261f = null;
                    o0Var2.f39257b = null;
                    o0Var2.f39258c = null;
                    o0Var2.f39260e = 2;
                    if (gVar2.a(arrayList, o0Var2) == aVar) {
                        return aVar;
                    }
                }
            }
            return Unit.f21786a;
        }
        yr.i.b(obj);
        us.g gVar4 = (us.g) this.f39261f;
        int i23 = this.f39262i;
        int i24 = 1024;
        if (i23 <= 1024) {
            i24 = i23;
        }
        i10 = this.f39263p - i23;
        it = this.f39264q;
        if (i10 >= 0) {
            arrayList = new ArrayList(i24);
            gVar2 = gVar4;
            i11 = 0;
            it2 = it;
            o0Var2 = this;
            while (true) {
                hasNext = it2.hasNext();
                int i222 = o0Var2.f39262i;
                if (!hasNext) {
                }
            }
            return Unit.f21786a;
        }
        m0Var = new m0(new Object[i24], 0);
        gVar = gVar4;
        o0Var = this;
        while (it.hasNext()) {
        }
        if (o0Var.f39266s) {
        }
        return Unit.f21786a;
    }
}
