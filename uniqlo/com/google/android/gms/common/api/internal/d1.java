package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zau;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class d1 extends zau {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f8526a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var, Looper looper) {
        super(looper);
        this.f8526a = f1Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 0) {
            if (i10 != 1) {
                Log.e("TransformedResultImpl", "TransformationResultHandler received unknown message type: " + i10);
                return;
            } else {
                RuntimeException runtimeException = (RuntimeException) message.obj;
                Log.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(runtimeException.getMessage())));
                throw runtimeException;
            }
        }
        com.google.android.gms.common.api.e eVar = (com.google.android.gms.common.api.e) message.obj;
        synchronized (this.f8526a.f8549c) {
            f1 f1Var = this.f8526a.f8547a;
            com.google.android.gms.common.internal.r.j(f1Var);
            if (eVar == null) {
                f1Var.b(new Status(13, "Transform returned null", null, null));
            } else if (eVar instanceof w0) {
                f1Var.b(null);
            } else {
                synchronized (f1Var.f8549c) {
                    f1Var.f8548b = eVar;
                    f1Var.c();
                }
            }
        }
    }
}
