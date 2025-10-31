package rt;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.w0;
import yr.h;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes2.dex */
public final class q {

    /* compiled from: KotlinExtensions.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ cs.a f30109a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Exception f30110b;

        public a(Exception exc, b bVar) {
            this.f30109a = bVar;
            this.f30110b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cs.a c10 = ds.b.c(this.f30109a);
            h.a aVar = yr.h.f37737b;
            c10.resumeWith(yr.i.a(this.f30110b));
        }
    }

    /* compiled from: KotlinExtensions.kt */
    @es.e(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    /* loaded from: classes2.dex */
    public static final class b extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f30111a;

        /* renamed from: b, reason: collision with root package name */
        public int f30112b;

        public b(cs.a aVar) {
            super(aVar);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30111a = obj;
            this.f30112b |= Integer.MIN_VALUE;
            return q.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@NotNull Exception exc, @NotNull cs.a<?> aVar) {
        b frame;
        int i10;
        if (aVar instanceof b) {
            frame = (b) aVar;
            int i11 = frame.f30112b;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                frame.f30112b = i11 - Integer.MIN_VALUE;
                Object obj = frame.f30111a;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = frame.f30112b;
                if (i10 == 0) {
                    if (i10 == 1) {
                        yr.i.b(obj);
                        return Unit.f21786a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                yr.i.b(obj);
                frame.getClass();
                frame.f30112b = 1;
                w0.f35006a.G0(frame.getContext(), new a(exc, frame));
                Intrinsics.checkNotNullParameter(frame, "frame");
                return aVar2;
            }
        }
        frame = new b(aVar);
        Object obj2 = frame.f30111a;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = frame.f30112b;
        if (i10 == 0) {
        }
    }
}
