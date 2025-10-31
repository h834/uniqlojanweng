package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p1.a;
import p1.g;

/* compiled from: AppCompatEmojiEditTextHelper.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final EditText f2616a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final p1.a f2617b;

    public k(@NonNull EditText editText) {
        this.f2616a = editText;
        this.f2617b = new p1.a(editText);
    }

    public final KeyListener a(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            this.f2617b.f26951a.getClass();
            if (!(keyListener instanceof p1.e)) {
                if (keyListener == null) {
                    return null;
                }
                if (!(keyListener instanceof NumberKeyListener)) {
                    return new p1.e(keyListener);
                }
                return keyListener;
            }
            return keyListener;
        }
        return keyListener;
    }

    public final void b(AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f2616a.getContext().obtainStyledAttributes(attributeSet, mp.t.I, i10, 0);
        try {
            boolean z10 = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z10 = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final InputConnection c(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        p1.a aVar = this.f2617b;
        if (inputConnection == null) {
            aVar.getClass();
            return null;
        }
        a.C0356a c0356a = aVar.f26951a;
        c0356a.getClass();
        if (!(inputConnection instanceof p1.c)) {
            return new p1.c(c0356a.f26952a, inputConnection, editorInfo);
        }
        return inputConnection;
    }

    public final void d(boolean z10) {
        p1.g gVar = this.f2617b.f26951a.f26953b;
        if (gVar.f26973d != z10) {
            if (gVar.f26972c != null) {
                androidx.emoji2.text.d a10 = androidx.emoji2.text.d.a();
                g.a aVar = gVar.f26972c;
                a10.getClass();
                u0.g.c(aVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a10.f3252a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a10.f3253b.remove(aVar);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            gVar.f26973d = z10;
            if (z10) {
                p1.g.a(gVar.f26970a, androidx.emoji2.text.d.a().b());
            }
        }
    }
}
