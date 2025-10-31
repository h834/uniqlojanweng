package vp;

import io.objectbox.relation.ToOne;
import java.io.Serializable;

/* compiled from: ToOneGetter.java */
/* loaded from: classes2.dex */
public interface g<SOURCE, TARGET> extends Serializable {
    ToOne<TARGET> B(SOURCE source);
}
