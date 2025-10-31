package rt;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Invocation.java */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Method f30101a;

    /* renamed from: b, reason: collision with root package name */
    public final List<?> f30102b;

    public j(Method method, ArrayList arrayList) {
        this.f30101a = method;
        this.f30102b = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        Method method = this.f30101a;
        return String.format("%s.%s() %s", method.getDeclaringClass().getName(), method.getName(), this.f30102b);
    }
}
