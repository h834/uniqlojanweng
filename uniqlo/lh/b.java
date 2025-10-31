package lh;

/* compiled from: ConstructorConstructor.java */
/* loaded from: classes2.dex */
public final class b implements m<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f22450a;

    public b(Class cls) {
        this.f22450a = cls;
    }

    @Override // lh.m
    public final Object w() {
        Class cls = this.f22450a;
        try {
            return s.f22497a.b(cls);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
        }
    }
}
