package ws;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineDispatcher.kt */
/* loaded from: classes2.dex */
public abstract class d0 extends kotlin.coroutines.a implements kotlin.coroutines.d {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f34915b = new a();

    /* compiled from: CoroutineDispatcher.kt */
    /* loaded from: classes2.dex */
    public static final class a extends kotlin.coroutines.b<kotlin.coroutines.d, d0> {

        /* compiled from: CoroutineDispatcher.kt */
        /* renamed from: ws.d0$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0502a extends ms.j implements Function1<CoroutineContext.Element, d0> {

            /* renamed from: a, reason: collision with root package name */
            public static final C0502a f34916a = new C0502a();

            public C0502a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final d0 invoke(CoroutineContext.Element element) {
                CoroutineContext.Element element2 = element;
                if (element2 instanceof d0) {
                    return (d0) element2;
                }
                return null;
            }
        }

        public a() {
            super(kotlin.coroutines.d.f21796l, C0502a.f34916a);
        }
    }

    public d0() {
        super(kotlin.coroutines.d.f21796l);
    }

    public abstract void G0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable);

    public void H0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        G0(coroutineContext, runnable);
    }

    public boolean I0() {
        return !(this instanceof n2);
    }

    @Override // kotlin.coroutines.d
    @NotNull
    public final bt.i a(@NotNull cs.a aVar) {
        return new bt.i(this, aVar);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b<E> key) {
        boolean z10;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key instanceof kotlin.coroutines.b) {
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            bVar.getClass();
            CoroutineContext.b<?> key2 = this.f21790a;
            Intrinsics.checkNotNullParameter(key2, "key");
            if (key2 != bVar && bVar.f21792b != key2) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                Intrinsics.checkNotNullParameter(this, "element");
                E e10 = (E) bVar.f21791a.invoke(this);
                if (e10 instanceof CoroutineContext.Element) {
                    return e10;
                }
            }
        } else if (kotlin.coroutines.d.f21796l == key) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public final CoroutineContext minusKey(@NotNull CoroutineContext.b<?> key) {
        boolean z10;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key instanceof kotlin.coroutines.b) {
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            bVar.getClass();
            CoroutineContext.b<?> key2 = this.f21790a;
            Intrinsics.checkNotNullParameter(key2, "key");
            if (key2 != bVar && bVar.f21792b != key2) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                Intrinsics.checkNotNullParameter(this, "element");
                if (((CoroutineContext.Element) bVar.f21791a.invoke(this)) != null) {
                    return kotlin.coroutines.e.f21798a;
                }
            }
        } else if (kotlin.coroutines.d.f21796l == key) {
            return kotlin.coroutines.e.f21798a;
        }
        return this;
    }

    @Override // kotlin.coroutines.d
    public final void s0(@NotNull cs.a<?> aVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        m mVar;
        bt.i iVar = (bt.i) aVar;
        do {
            atomicReferenceFieldUpdater = bt.i.f6972p;
        } while (atomicReferenceFieldUpdater.get(iVar) == bt.j.f6978b);
        Object obj = atomicReferenceFieldUpdater.get(iVar);
        if (obj instanceof m) {
            mVar = (m) obj;
        } else {
            mVar = null;
        }
        if (mVar != null) {
            mVar.p();
        }
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '@' + k0.a(this);
    }
}
