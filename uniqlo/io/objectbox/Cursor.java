package io.objectbox;

import io.objectbox.exception.DbException;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import vp.g;

/* loaded from: classes2.dex */
public abstract class Cursor<T> implements Closeable {
    static boolean LOG_READ_NOT_CLOSED = false;
    protected static final int PUT_FLAG_COMPLETE = 2;
    protected static final int PUT_FLAG_FIRST = 1;
    static boolean TRACK_CREATION_STACK;
    protected final BoxStore boxStoreForEntities;
    protected boolean closed;
    private final Throwable creationThrowable;
    protected final long cursor;
    protected final c<T> entityInfo;
    protected final boolean readOnly;
    protected final Transaction tx;

    public Cursor(Transaction transaction, long j10, c<T> cVar, BoxStore boxStore) {
        Throwable th2;
        if (transaction != null) {
            this.tx = transaction;
            this.readOnly = transaction.f17320c;
            this.cursor = j10;
            this.entityInfo = cVar;
            this.boxStoreForEntities = boxStore;
            for (f<T> fVar : cVar.getAllProperties()) {
                if (!fVar.f17374p) {
                    int propertyId = getPropertyId(fVar.f17371e);
                    int i10 = fVar.f17368b;
                    if (i10 > 0) {
                        if (i10 == propertyId) {
                            fVar.f17374p = true;
                        } else {
                            throw new DbException(fVar + " does not match ID in DB: " + propertyId);
                        }
                    } else {
                        throw new IllegalStateException("Illegal property ID " + i10 + " for " + fVar);
                    }
                }
            }
            if (TRACK_CREATION_STACK) {
                th2 = new Throwable();
            } else {
                th2 = null;
            }
            this.creationThrowable = th2;
            nativeSetBoxStoreForEntities(j10, boxStore);
            return;
        }
        throw new IllegalArgumentException("Transaction is null");
    }

    public static native long collect002033(long j10, long j11, int i10, int i11, long j12, int i12, long j13, int i13, float f10, int i14, float f11, int i15, float f12, int i16, double d5, int i17, double d10, int i18, double d11);

    public static native long collect004000(long j10, long j11, int i10, int i11, long j12, int i12, long j13, int i13, long j14, int i14, long j15);

    public static native long collect313311(long j10, long j11, int i10, int i11, String str, int i12, String str2, int i13, String str3, int i14, byte[] bArr, int i15, long j12, int i16, long j13, int i17, long j14, int i18, int i19, int i20, int i21, int i22, int i23, int i24, float f10, int i25, double d5);

    public static native long collect400000(long j10, long j11, int i10, int i11, String str, int i12, String str2, int i13, String str3, int i14, String str4);

    public static native long collect430000(long j10, long j11, int i10, int i11, String str, int i12, String str2, int i13, String str3, int i14, String str4, int i15, byte[] bArr, int i16, byte[] bArr2, int i17, byte[] bArr3);

    public static native long collectStringArray(long j10, long j11, int i10, int i11, String[] strArr);

    public static native long collectStringList(long j10, long j11, int i10, int i11, List<String> list);

    public static native boolean nativeDeleteEntity(long j10, long j11);

    public static native Object nativeFirstEntity(long j10);

    public static native Object nativeGetEntity(long j10, long j11);

    public static native long nativeLookupKeyUsingIndex(long j10, int i10, String str);

    public static native Object nativeNextEntity(long j10);

    public static native boolean nativeSeek(long j10, long j11);

    /* JADX WARN: Multi-variable type inference failed */
    public <TARGET> void checkApplyToManyToDb(List<TARGET> list, Class<TARGET> cls) {
        LinkedHashMap linkedHashMap;
        boolean z10;
        if (list instanceof ToMany) {
            ToMany toMany = (ToMany) list;
            LinkedHashMap linkedHashMap2 = toMany.f17428f;
            boolean z11 = true;
            boolean z12 = false;
            if ((linkedHashMap2 != null && !linkedHashMap2.isEmpty()) || ((linkedHashMap = toMany.f17429i) != null && !linkedHashMap.isEmpty())) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                synchronized (toMany) {
                    try {
                        if (toMany.f17430p == null) {
                            toMany.f17430p = new ArrayList();
                            toMany.f17431q = new ArrayList();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        while (true) {
                            try {
                                break;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        throw th;
                    }
                }
                toMany.f17424b.getClass();
                long id2 = toMany.f17424b.f37726a.getIdGetter().getId(toMany.f17423a);
                if (id2 != 0) {
                    vp.b<TARGET> idGetter = toMany.f17424b.f37727b.getIdGetter();
                    LinkedHashMap linkedHashMap3 = toMany.f17428f;
                    LinkedHashMap linkedHashMap4 = toMany.f17429i;
                    toMany.f17424b.getClass();
                    g<TARGET, Object> gVar = toMany.f17424b.f37729d;
                    synchronized (toMany) {
                        if (linkedHashMap3 != null) {
                            try {
                                if (!linkedHashMap3.isEmpty()) {
                                    for (Object obj : linkedHashMap3.keySet()) {
                                        ToOne B = gVar.B(obj);
                                        if (B != 0) {
                                            if (B.a() != id2) {
                                                B.c(toMany.f17423a);
                                                toMany.f17430p.add(obj);
                                            } else if (idGetter.getId(obj) == 0) {
                                                toMany.f17430p.add(obj);
                                            }
                                        } else {
                                            throw new IllegalStateException("The ToOne property for " + toMany.f17424b.f37727b.getEntityName() + "." + toMany.f17424b.f37728c.f17369c + " is null");
                                        }
                                    }
                                    linkedHashMap3.clear();
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                while (true) {
                                    try {
                                        break;
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                }
                                throw th;
                            }
                        }
                        if (linkedHashMap4 != null) {
                            for (Object obj2 : linkedHashMap4.keySet()) {
                                ToOne<TARGET> B2 = gVar.B(obj2);
                                if (B2.a() == id2) {
                                    B2.c(null);
                                    if (idGetter.getId(obj2) != 0) {
                                        toMany.f17430p.add(obj2);
                                    }
                                }
                            }
                            linkedHashMap4.clear();
                        }
                        if (toMany.f17430p.isEmpty() && toMany.f17431q.isEmpty()) {
                            z11 = false;
                        }
                    }
                    z12 = z11;
                } else {
                    throw new IllegalStateException("Source entity has no ID (should have been put before)");
                }
            }
            if (z12) {
                Cursor<TARGET> relationTargetCursor = getRelationTargetCursor(cls);
                try {
                    toMany.i(relationTargetCursor);
                    if (relationTargetCursor != null) {
                        relationTargetCursor.close();
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.closed) {
            this.closed = true;
            Transaction transaction = this.tx;
            if (transaction != null && !transaction.f17319b.f17314w) {
                nativeDestroy(this.cursor);
            }
        }
    }

    public long count(long j10) {
        return nativeCount(this.cursor, j10);
    }

    public void deleteAll() {
        nativeDeleteAll(this.cursor);
    }

    public boolean deleteEntity(long j10) {
        return nativeDeleteEntity(this.cursor, j10);
    }

    public void finalize() {
        if (!this.closed) {
            if (!this.readOnly || LOG_READ_NOT_CLOSED) {
                System.err.println("Cursor was not closed.");
                if (this.creationThrowable != null) {
                    System.err.println("Cursor was initially created here:");
                    this.creationThrowable.printStackTrace();
                }
                System.err.flush();
            }
            close();
            super.finalize();
        }
    }

    public T first() {
        return (T) nativeFirstEntity(this.cursor);
    }

    public T get(long j10) {
        return (T) nativeGetEntity(this.cursor, j10);
    }

    public List<T> getAll() {
        return nativeGetAllEntities(this.cursor);
    }

    public List<T> getBacklinkEntities(int i10, f<?> fVar, long j10) {
        try {
            return nativeGetBacklinkEntities(this.cursor, i10, fVar.a(), j10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Please check if the given property belongs to a valid @Relation: " + fVar, e10);
        }
    }

    public long[] getBacklinkIds(int i10, f<?> fVar, long j10) {
        try {
            return nativeGetBacklinkIds(this.cursor, i10, fVar.a(), j10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Please check if the given property belongs to a valid @Relation: " + fVar, e10);
        }
    }

    public c<T> getEntityInfo() {
        return this.entityInfo;
    }

    public abstract long getId(T t7);

    public int getPropertyId(String str) {
        return nativePropertyId(this.cursor, str);
    }

    public List<T> getRelationEntities(int i10, int i11, long j10, boolean z10) {
        return nativeGetRelationEntities(this.cursor, i10, i11, j10, z10);
    }

    public long[] getRelationIds(int i10, int i11, long j10, boolean z10) {
        return nativeGetRelationIds(this.cursor, i10, i11, j10, z10);
    }

    public <TARGET> Cursor<TARGET> getRelationTargetCursor(Class<TARGET> cls) {
        c cVar = (c) this.boxStoreForEntities.f17305e.get(cls);
        return cVar.getCursorFactory().createCursor(this.tx, nativeGetCursorFor(this.cursor, cVar.getEntityId()), this.boxStoreForEntities);
    }

    public Transaction getTx() {
        return this.tx;
    }

    public long internalHandle() {
        return this.cursor;
    }

    public boolean isClosed() {
        return this.closed;
    }

    public boolean isObsolete() {
        Transaction transaction = this.tx;
        if (transaction.f17321d != transaction.f17319b.f17316y) {
            return true;
        }
        return false;
    }

    public long lookupKeyUsingIndex(int i10, String str) {
        return nativeLookupKeyUsingIndex(this.cursor, i10, str);
    }

    public void modifyRelations(int i10, long j10, long[] jArr, boolean z10) {
        nativeModifyRelations(this.cursor, i10, j10, jArr, z10);
    }

    public void modifyRelationsSingle(int i10, long j10, long j11, boolean z10) {
        nativeModifyRelationsSingle(this.cursor, i10, j10, j11, z10);
    }

    public native long nativeCount(long j10, long j11);

    public native void nativeDeleteAll(long j10);

    public native void nativeDestroy(long j10);

    public native List<T> nativeGetAllEntities(long j10);

    public native List<T> nativeGetBacklinkEntities(long j10, int i10, int i11, long j11);

    public native long[] nativeGetBacklinkIds(long j10, int i10, int i11, long j11);

    public native long nativeGetCursorFor(long j10, int i10);

    public native List<T> nativeGetRelationEntities(long j10, int i10, int i11, long j11, boolean z10);

    public native long[] nativeGetRelationIds(long j10, int i10, int i11, long j11, boolean z10);

    public native void nativeModifyRelations(long j10, int i10, long j11, long[] jArr, boolean z10);

    public native void nativeModifyRelationsSingle(long j10, int i10, long j11, long j12, boolean z10);

    public native int nativePropertyId(long j10, String str);

    public native long nativeRenew(long j10);

    public native void nativeSetBoxStoreForEntities(long j10, Object obj);

    public T next() {
        return (T) nativeNextEntity(this.cursor);
    }

    public abstract long put(T t7);

    public void renew() {
        nativeRenew(this.cursor);
    }

    public boolean seek(long j10) {
        return nativeSeek(this.cursor, j10);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Cursor ");
        sb2.append(Long.toString(this.cursor, 16));
        if (isClosed()) {
            str = "(closed)";
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }
}
