package io.objectbox;

import java.io.Serializable;

/* compiled from: EntityInfo.java */
/* loaded from: classes2.dex */
public interface c<T> extends Serializable {
    f<T>[] getAllProperties();

    vp.a<T> getCursorFactory();

    String getDbName();

    Class<T> getEntityClass();

    int getEntityId();

    String getEntityName();

    vp.b<T> getIdGetter();
}
