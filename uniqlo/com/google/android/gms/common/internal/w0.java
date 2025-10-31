package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.internal.c;
import com.google.android.gms.internal.common.zzi;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class w0 extends zzi {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f8803a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c cVar, Looper looper) {
        super(looper);
        this.f8803a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        c.a aVar;
        c.a aVar2;
        fb.b bVar;
        fb.b bVar2;
        fb.b bVar3;
        fb.b bVar4;
        boolean z10;
        ArrayList arrayList7;
        ArrayList arrayList8;
        boolean z11 = false;
        PendingIntent pendingIntent = null;
        if (this.f8803a.zzd.get() != message.arg1) {
            int i10 = message.what;
            if (i10 == 2 || i10 == 1 || i10 == 7) {
                z11 = true;
            }
            if (z11) {
                x0 x0Var = (x0) message.obj;
                x0Var.b();
                synchronized (x0Var) {
                    x0Var.f8804a = null;
                }
                arrayList7 = x0Var.f8806c.zzt;
                synchronized (arrayList7) {
                    arrayList8 = x0Var.f8806c.zzt;
                    arrayList8.remove(x0Var);
                }
                return;
            }
            return;
        }
        int i11 = message.what;
        if ((i11 != 1 && i11 != 7 && ((i11 != 4 || this.f8803a.enableLocalFallback()) && message.what != 5)) || this.f8803a.isConnecting()) {
            int i12 = message.what;
            if (i12 == 4) {
                this.f8803a.zzB = new fb.b(message.arg2);
                if (c.zzo(this.f8803a)) {
                    c cVar = this.f8803a;
                    z10 = cVar.zzC;
                    if (!z10) {
                        cVar.zzp(3, null);
                        return;
                    }
                }
                c cVar2 = this.f8803a;
                bVar3 = cVar2.zzB;
                if (bVar3 != null) {
                    bVar4 = cVar2.zzB;
                } else {
                    bVar4 = new fb.b(8);
                }
                this.f8803a.zzc.a(bVar4);
                this.f8803a.onConnectionFailed(bVar4);
                return;
            }
            if (i12 == 5) {
                c cVar3 = this.f8803a;
                bVar = cVar3.zzB;
                if (bVar != null) {
                    bVar2 = cVar3.zzB;
                } else {
                    bVar2 = new fb.b(8);
                }
                this.f8803a.zzc.a(bVar2);
                this.f8803a.onConnectionFailed(bVar2);
                return;
            }
            if (i12 == 3) {
                Object obj2 = message.obj;
                if (obj2 instanceof PendingIntent) {
                    pendingIntent = (PendingIntent) obj2;
                }
                fb.b bVar5 = new fb.b(message.arg2, pendingIntent);
                this.f8803a.zzc.a(bVar5);
                this.f8803a.onConnectionFailed(bVar5);
                return;
            }
            if (i12 == 6) {
                this.f8803a.zzp(5, null);
                c cVar4 = this.f8803a;
                aVar = cVar4.zzw;
                if (aVar != null) {
                    aVar2 = cVar4.zzw;
                    aVar2.b(message.arg2);
                }
                this.f8803a.onConnectionSuspended(message.arg2);
                c.zzn(this.f8803a, 5, 1, null);
                return;
            }
            if (i12 == 2 && !this.f8803a.isConnected()) {
                x0 x0Var2 = (x0) message.obj;
                x0Var2.b();
                synchronized (x0Var2) {
                    x0Var2.f8804a = null;
                }
                arrayList5 = x0Var2.f8806c.zzt;
                synchronized (arrayList5) {
                    arrayList6 = x0Var2.f8806c.zzt;
                    arrayList6.remove(x0Var2);
                }
                return;
            }
            int i13 = message.what;
            if (i13 == 2 || i13 == 1 || i13 == 7) {
                z11 = true;
            }
            if (z11) {
                x0 x0Var3 = (x0) message.obj;
                synchronized (x0Var3) {
                    obj = x0Var3.f8804a;
                    if (x0Var3.f8805b) {
                        Log.w("GmsClient", "Callback proxy " + x0Var3.toString() + " being reused. This is not safe.");
                    }
                }
                if (obj != null) {
                    try {
                        x0Var3.a();
                    } catch (RuntimeException e10) {
                        throw e10;
                    }
                }
                synchronized (x0Var3) {
                    x0Var3.f8805b = true;
                }
                synchronized (x0Var3) {
                    x0Var3.f8804a = null;
                }
                arrayList3 = x0Var3.f8806c.zzt;
                synchronized (arrayList3) {
                    arrayList4 = x0Var3.f8806c.zzt;
                    arrayList4.remove(x0Var3);
                }
                return;
            }
            Log.wtf("GmsClient", ag.x.f("Don't know how to handle message: ", i13), new Exception());
            return;
        }
        x0 x0Var4 = (x0) message.obj;
        x0Var4.b();
        synchronized (x0Var4) {
            x0Var4.f8804a = null;
        }
        arrayList = x0Var4.f8806c.zzt;
        synchronized (arrayList) {
            arrayList2 = x0Var4.f8806c.zzt;
            arrayList2.remove(x0Var4);
        }
    }
}
