package vp;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* compiled from: CursorFactory.java */
/* loaded from: classes2.dex */
public interface a<T> {
    Cursor<T> createCursor(Transaction transaction, long j10, BoxStore boxStore);
}
