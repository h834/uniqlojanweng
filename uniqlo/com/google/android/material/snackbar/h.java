package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.lang.ref.WeakReference;

/* compiled from: SnackbarManager.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    public static h f9481e;

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final Object f9482a = new Object();

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final Handler f9483b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: c, reason: collision with root package name */
    public c f9484c;

    /* renamed from: d, reason: collision with root package name */
    public c f9485d;

    /* compiled from: SnackbarManager.java */
    /* loaded from: classes2.dex */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NonNull Message message) {
            if (message.what != 0) {
                return false;
            }
            h hVar = h.this;
            c cVar = (c) message.obj;
            synchronized (hVar.f9482a) {
                if (hVar.f9484c == cVar || hVar.f9485d == cVar) {
                    hVar.a(cVar, 2);
                }
            }
            return true;
        }
    }

    /* compiled from: SnackbarManager.java */
    /* loaded from: classes2.dex */
    public interface b {
        void b();

        void c(int i10);
    }

    /* compiled from: SnackbarManager.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<b> f9487a;

        /* renamed from: b, reason: collision with root package name */
        public int f9488b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f9489c;

        public c(int i10, BaseTransientBottomBar.c cVar) {
            this.f9487a = new WeakReference<>(cVar);
            this.f9488b = i10;
        }
    }

    public static h b() {
        if (f9481e == null) {
            f9481e = new h();
        }
        return f9481e;
    }

    public final boolean a(@NonNull c cVar, int i10) {
        b bVar = cVar.f9487a.get();
        if (bVar != null) {
            this.f9483b.removeCallbacksAndMessages(cVar);
            bVar.c(i10);
            return true;
        }
        return false;
    }

    public final boolean c(BaseTransientBottomBar.c cVar) {
        boolean z10;
        c cVar2 = this.f9484c;
        if (cVar2 == null) {
            return false;
        }
        if (cVar != null && cVar2.f9487a.get() == cVar) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    public final void d(@NonNull c cVar) {
        int i10 = cVar.f9488b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            if (i10 == -1) {
                i10 = 1500;
            } else {
                i10 = 2750;
            }
        }
        Handler handler = this.f9483b;
        handler.removeCallbacksAndMessages(cVar);
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }
}
