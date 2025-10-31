package zs;

import bt.y;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.o1;
import yr.h;

/* compiled from: StateFlow.kt */
/* loaded from: classes2.dex */
public final class s<T> extends at.a<u> implements p<T>, e {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f39328e = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_state");
    private volatile Object _state;

    /* renamed from: d, reason: collision with root package name */
    public int f39329d;

    /* compiled from: StateFlow.kt */
    @es.e(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {384, 396, 401}, m = "collect")
    /* loaded from: classes2.dex */
    public static final class a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public s f39330a;

        /* renamed from: b, reason: collision with root package name */
        public f f39331b;

        /* renamed from: c, reason: collision with root package name */
        public u f39332c;

        /* renamed from: d, reason: collision with root package name */
        public o1 f39333d;

        /* renamed from: e, reason: collision with root package name */
        public Object f39334e;

        /* renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f39335f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ s<T> f39336i;

        /* renamed from: p, reason: collision with root package name */
        public int f39337p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s<T> sVar, cs.a<? super a> aVar) {
            super(aVar);
            this.f39336i = sVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39335f = obj;
            this.f39337p |= Integer.MIN_VALUE;
            return this.f39336i.a(null, this);
        }
    }

    public s(@NotNull Object obj) {
        this._state = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e4, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r13, r14) != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c8, code lost:
    
        if (0 == 0) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d0 A[Catch: all -> 0x00dc, TryCatch #3 {all -> 0x00dc, blocks: (B:13:0x0035, B:14:0x00c8, B:16:0x00d0, B:19:0x00d7, B:20:0x00db, B:24:0x00e0, B:26:0x0101, B:30:0x0118, B:35:0x00e6, B:38:0x00ed, B:46:0x004c, B:48:0x0057, B:49:0x00b9), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v5, types: [S extends at.b<?>[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r14v7, types: [at.b[]] */
    /* JADX WARN: Type inference failed for: r2v6, types: [S extends at.b<?>[], at.b[]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0128 -> B:14:0x00c8). Please report as a decompilation issue!!! */
    @Override // zs.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull f<? super T> fVar, @NotNull cs.a<?> aVar) {
        a aVar2;
        ds.a aVar3;
        int i10;
        s<T> sVar;
        u uVar;
        u[] uVarArr;
        u uVar2;
        o1 o1Var;
        f fVar2;
        Object obj;
        Object andSet;
        ?? r14;
        T t7;
        try {
            if (aVar instanceof a) {
                aVar2 = (a) aVar;
                int i11 = aVar2.f39337p;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    aVar2.f39337p = i11 - Integer.MIN_VALUE;
                    Object obj2 = aVar2.f39335f;
                    aVar3 = ds.a.COROUTINE_SUSPENDED;
                    i10 = aVar2.f39337p;
                    if (i10 == 0) {
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 == 3) {
                                    obj = aVar2.f39334e;
                                    o1Var = aVar2.f39333d;
                                    uVar = aVar2.f39332c;
                                    fVar2 = aVar2.f39331b;
                                    sVar = aVar2.f39330a;
                                    yr.i.b(obj2);
                                    r14 = f39328e.get(sVar);
                                    if (o1Var != null && !o1Var.isActive()) {
                                        throw o1Var.getCancellationException();
                                    }
                                    if (r14 == at.j.f6314a) {
                                        t7 = null;
                                    } else {
                                        t7 = r14;
                                    }
                                    aVar2.f39330a = sVar;
                                    aVar2.f39331b = fVar2;
                                    aVar2.f39332c = uVar;
                                    aVar2.f39333d = o1Var;
                                    aVar2.f39334e = r14;
                                    aVar2.f39337p = 2;
                                    if (fVar2.d(t7, aVar2) == aVar3) {
                                        return aVar3;
                                    }
                                    obj = r14;
                                    uVar.getClass();
                                    andSet = u.f39340a.getAndSet(uVar, t.f39338a);
                                    Intrinsics.c(andSet);
                                    if (andSet == t.f39339b) {
                                        if (1 == 0) {
                                            aVar2.f39330a = sVar;
                                            aVar2.f39331b = fVar2;
                                            aVar2.f39332c = uVar;
                                            aVar2.f39333d = o1Var;
                                            aVar2.f39334e = obj;
                                            aVar2.f39337p = 3;
                                            if (uVar.b(aVar2) == aVar3) {
                                                return aVar3;
                                            }
                                        }
                                    }
                                    r14 = f39328e.get(sVar);
                                    if (o1Var != null) {
                                        throw o1Var.getCancellationException();
                                    }
                                    if (r14 == at.j.f6314a) {
                                    }
                                    aVar2.f39330a = sVar;
                                    aVar2.f39331b = fVar2;
                                    aVar2.f39332c = uVar;
                                    aVar2.f39333d = o1Var;
                                    aVar2.f39334e = r14;
                                    aVar2.f39337p = 2;
                                    if (fVar2.d(t7, aVar2) == aVar3) {
                                    }
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                obj = aVar2.f39334e;
                                o1Var = aVar2.f39333d;
                                uVar = aVar2.f39332c;
                                fVar2 = aVar2.f39331b;
                                sVar = aVar2.f39330a;
                                yr.i.b(obj2);
                                uVar.getClass();
                                andSet = u.f39340a.getAndSet(uVar, t.f39338a);
                                Intrinsics.c(andSet);
                                if (andSet == t.f39339b) {
                                }
                                r14 = f39328e.get(sVar);
                                if (o1Var != null) {
                                }
                                if (r14 == at.j.f6314a) {
                                }
                                aVar2.f39330a = sVar;
                                aVar2.f39331b = fVar2;
                                aVar2.f39332c = uVar;
                                aVar2.f39333d = o1Var;
                                aVar2.f39334e = r14;
                                aVar2.f39337p = 2;
                                if (fVar2.d(t7, aVar2) == aVar3) {
                                }
                            }
                        } else {
                            uVar = aVar2.f39332c;
                            fVar = aVar2.f39331b;
                            sVar = aVar2.f39330a;
                            yr.i.b(obj2);
                        }
                    } else {
                        yr.i.b(obj2);
                        synchronized (this) {
                            ?? r142 = this.f6277a;
                            if (r142 == 0) {
                                u[] uVarArr2 = new u[2];
                                this.f6277a = uVarArr2;
                                uVarArr = uVarArr2;
                            } else {
                                int i12 = this.f6278b;
                                int length = r142.length;
                                uVarArr = r142;
                                if (i12 >= length) {
                                    Object[] copyOf = Arrays.copyOf((Object[]) r142, r142.length * 2);
                                    Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
                                    this.f6277a = (at.b[]) copyOf;
                                    uVarArr = (at.b[]) copyOf;
                                }
                            }
                            int i13 = this.f6279c;
                            do {
                                u uVar3 = uVarArr[i13];
                                uVar2 = uVar3;
                                if (uVar3 == null) {
                                    u uVar4 = new u();
                                    uVarArr[i13] = uVar4;
                                    uVar2 = uVar4;
                                }
                                i13++;
                                if (i13 >= uVarArr.length) {
                                    i13 = 0;
                                }
                            } while (!uVar2.a(this));
                            this.f6279c = i13;
                            this.f6278b++;
                        }
                        uVar = uVar2;
                        try {
                            if (fVar instanceof w) {
                                aVar2.f39330a = this;
                                aVar2.f39331b = fVar;
                                aVar2.f39332c = uVar;
                                aVar2.f39337p = 1;
                                if (((w) fVar).a(aVar2) == aVar3) {
                                    return aVar3;
                                }
                            }
                            sVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            sVar = this;
                            synchronized (sVar) {
                                int i14 = sVar.f6278b - 1;
                                sVar.f6278b = i14;
                                if (i14 == 0) {
                                    sVar.f6279c = 0;
                                }
                                Intrinsics.d(uVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                                uVar.c(sVar);
                            }
                            throw th;
                        }
                    }
                    o1Var = (o1) aVar2.getContext().get(o1.b.f34963a);
                    fVar2 = fVar;
                    obj = null;
                    r14 = f39328e.get(sVar);
                    if (o1Var != null) {
                    }
                    if (r14 == at.j.f6314a) {
                    }
                    aVar2.f39330a = sVar;
                    aVar2.f39331b = fVar2;
                    aVar2.f39332c = uVar;
                    aVar2.f39333d = o1Var;
                    aVar2.f39334e = r14;
                    aVar2.f39337p = 2;
                    if (fVar2.d(t7, aVar2) == aVar3) {
                    }
                }
            }
            if (i10 == 0) {
            }
            o1Var = (o1) aVar2.getContext().get(o1.b.f34963a);
            fVar2 = fVar;
            obj = null;
            r14 = f39328e.get(sVar);
            if (o1Var != null) {
            }
            if (r14 == at.j.f6314a) {
            }
            aVar2.f39330a = sVar;
            aVar2.f39331b = fVar2;
            aVar2.f39332c = uVar;
            aVar2.f39333d = o1Var;
            aVar2.f39334e = r14;
            aVar2.f39337p = 2;
            if (fVar2.d(t7, aVar2) == aVar3) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        aVar2 = new a(this, aVar);
        Object obj22 = aVar2.f39335f;
        aVar3 = ds.a.COROUTINE_SUSPENDED;
        i10 = aVar2.f39337p;
    }

    public final T b() {
        y yVar = at.j.f6314a;
        T t7 = (T) f39328e.get(this);
        if (t7 == yVar) {
            return null;
        }
        return t7;
    }

    @Override // zs.f
    public final Object d(T t7, @NotNull cs.a<? super Unit> aVar) {
        setValue(t7);
        return Unit.f21786a;
    }

    @Override // zs.p
    public final void setValue(T t7) {
        int i10;
        Object obj;
        y yVar;
        boolean z10;
        boolean z11;
        if (t7 == null) {
            t7 = (T) at.j.f6314a;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f39328e;
            if (!Intrinsics.a(atomicReferenceFieldUpdater.get(this), t7)) {
                atomicReferenceFieldUpdater.set(this, t7);
                int i11 = this.f39329d;
                if ((i11 & 1) == 0) {
                    int i12 = i11 + 1;
                    this.f39329d = i12;
                    Object obj2 = this.f6277a;
                    Unit unit = Unit.f21786a;
                    while (true) {
                        u[] uVarArr = (u[]) obj2;
                        if (uVarArr != null) {
                            for (u uVar : uVarArr) {
                                if (uVar != null) {
                                    while (true) {
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = u.f39340a;
                                        Object obj3 = atomicReferenceFieldUpdater2.get(uVar);
                                        if (obj3 != null && obj3 != (yVar = t.f39339b)) {
                                            y yVar2 = t.f39338a;
                                            if (obj3 == yVar2) {
                                                while (true) {
                                                    if (atomicReferenceFieldUpdater2.compareAndSet(uVar, obj3, yVar)) {
                                                        z10 = true;
                                                        break;
                                                    } else if (atomicReferenceFieldUpdater2.get(uVar) != obj3) {
                                                        z10 = false;
                                                        break;
                                                    }
                                                }
                                                if (z10) {
                                                    break;
                                                }
                                            } else {
                                                while (true) {
                                                    if (atomicReferenceFieldUpdater2.compareAndSet(uVar, obj3, yVar2)) {
                                                        z11 = true;
                                                        break;
                                                    } else if (atomicReferenceFieldUpdater2.get(uVar) != obj3) {
                                                        z11 = false;
                                                        break;
                                                    }
                                                }
                                                if (z11) {
                                                    h.a aVar = yr.h.f37737b;
                                                    ((ws.m) obj3).resumeWith(Unit.f21786a);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        synchronized (this) {
                            i10 = this.f39329d;
                            if (i10 == i12) {
                                this.f39329d = i12 + 1;
                                return;
                            } else {
                                obj = this.f6277a;
                                Unit unit2 = Unit.f21786a;
                            }
                        }
                        obj2 = obj;
                        i12 = i10;
                    }
                } else {
                    this.f39329d = i11 + 2;
                }
            }
        }
    }
}
