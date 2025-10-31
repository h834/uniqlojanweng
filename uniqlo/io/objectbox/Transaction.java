package io.objectbox;

import io.objectbox.exception.DbException;
import java.io.Closeable;
import java.io.PrintStream;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class Transaction implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final long f17318a;

    /* renamed from: b, reason: collision with root package name */
    public final BoxStore f17319b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f17320c;

    /* renamed from: d, reason: collision with root package name */
    public int f17321d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f17322e;

    public Transaction(BoxStore boxStore, long j10, int i10) {
        this.f17319b = boxStore;
        this.f17318a = j10;
        this.f17321d = i10;
        this.f17320c = nativeIsReadOnly(j10);
    }

    public final <T> Cursor<T> C(Class<T> cls) {
        a();
        BoxStore boxStore = this.f17319b;
        c cVar = (c) boxStore.f17305e.get(cls);
        vp.a<T> cursorFactory = cVar.getCursorFactory();
        long nativeCreateCursor = nativeCreateCursor(this.f17318a, cVar.getDbName(), cls);
        if (nativeCreateCursor != 0) {
            return cursorFactory.createCursor(this, nativeCreateCursor, boxStore);
        }
        throw new DbException("Could not create native cursor");
    }

    public final void a() {
        if (!this.f17322e) {
        } else {
            throw new IllegalStateException("Transaction is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.f17322e) {
            this.f17322e = true;
            BoxStore boxStore = this.f17319b;
            synchronized (boxStore.f17309q) {
                boxStore.f17309q.remove(this);
            }
            if (!nativeIsOwnerThread(this.f17318a)) {
                boolean nativeIsActive = nativeIsActive(this.f17318a);
                boolean nativeIsRecycled = nativeIsRecycled(this.f17318a);
                if (nativeIsActive || nativeIsRecycled) {
                    String str = " (initial commit count: " + this.f17321d + ").";
                    if (nativeIsActive) {
                        System.err.println("Transaction is still active" + str);
                    } else {
                        System.out.println("Hint: use closeThreadResources() to avoid finalizing recycled transactions" + str);
                        System.out.flush();
                    }
                    System.err.flush();
                }
            }
            if (!this.f17319b.f17314w) {
                nativeDestroy(this.f17318a);
            }
        }
    }

    public final void finalize() {
        close();
        super.finalize();
    }

    public final void h() {
        int i10;
        a();
        int[] nativeCommit = nativeCommit(this.f17318a);
        BoxStore boxStore = this.f17319b;
        synchronized (boxStore.f17315x) {
            boxStore.f17316y++;
            if (boxStore.u) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder("TX committed. New commit count: ");
                sb2.append(boxStore.f17316y);
                sb2.append(", entity types affected: ");
                if (nativeCommit != null) {
                    i10 = nativeCommit.length;
                } else {
                    i10 = 0;
                }
                sb2.append(i10);
                printStream.println(sb2.toString());
            }
        }
        Iterator it = boxStore.f17308p.values().iterator();
        while (it.hasNext()) {
            ThreadLocal<Cursor<T>> threadLocal = ((a) it.next()).f17325c;
            Cursor cursor = (Cursor) threadLocal.get();
            if (cursor != null) {
                threadLocal.remove();
                cursor.close();
            }
        }
        if (nativeCommit != null) {
            boxStore.f17311s.c(null, nativeCommit);
        }
    }

    public native void nativeAbort(long j10);

    public native int[] nativeCommit(long j10);

    public native long nativeCreateCursor(long j10, String str, Class<?> cls);

    public native void nativeDestroy(long j10);

    public native boolean nativeIsActive(long j10);

    public native boolean nativeIsOwnerThread(long j10);

    public native boolean nativeIsReadOnly(long j10);

    public native boolean nativeIsRecycled(long j10);

    public native void nativeRecycle(long j10);

    public native void nativeRenew(long j10);

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TX ");
        sb2.append(Long.toString(this.f17318a, 16));
        sb2.append(" (");
        if (this.f17320c) {
            str = "read-only";
        } else {
            str = "write";
        }
        sb2.append(str);
        sb2.append(", initialCommitCount=");
        return a0.f.k(sb2, this.f17321d, ")");
    }
}
