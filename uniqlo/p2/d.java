package p2;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;
import p2.e;

/* compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
/* loaded from: classes.dex */
public final class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f26980a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Looper looper) {
        super(looper);
        this.f26980a = eVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        e eVar = this.f26980a;
        eVar.getClass();
        int i10 = message.what;
        e.a aVar = null;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    AtomicReference<RuntimeException> atomicReference = eVar.f26985d;
                    IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
                    while (!atomicReference.compareAndSet(null, illegalStateException) && atomicReference.get() == null) {
                    }
                } else {
                    eVar.f26986e.a();
                }
            } else {
                e.a aVar2 = (e.a) message.obj;
                int i11 = aVar2.f26988a;
                int i12 = aVar2.f26989b;
                MediaCodec.CryptoInfo cryptoInfo = aVar2.f26991d;
                long j10 = aVar2.f26992e;
                int i13 = aVar2.f26993f;
                try {
                    synchronized (e.h) {
                        eVar.f26982a.queueSecureInputBuffer(i11, i12, cryptoInfo, j10, i13);
                    }
                } catch (RuntimeException e10) {
                    AtomicReference<RuntimeException> atomicReference2 = eVar.f26985d;
                    while (!atomicReference2.compareAndSet(null, e10) && atomicReference2.get() == null) {
                    }
                }
                aVar = aVar2;
            }
        } else {
            e.a aVar3 = (e.a) message.obj;
            try {
                eVar.f26982a.queueInputBuffer(aVar3.f26988a, aVar3.f26989b, aVar3.f26990c, aVar3.f26992e, aVar3.f26993f);
            } catch (RuntimeException e11) {
                AtomicReference<RuntimeException> atomicReference3 = eVar.f26985d;
                while (!atomicReference3.compareAndSet(null, e11) && atomicReference3.get() == null) {
                }
            }
            aVar = aVar3;
        }
        if (aVar != null) {
            ArrayDeque<e.a> arrayDeque = e.f26981g;
            synchronized (arrayDeque) {
                arrayDeque.add(aVar);
            }
        }
    }
}
