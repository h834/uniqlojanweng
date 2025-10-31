package xe;

/* compiled from: DeliveryMechanism.java */
/* loaded from: classes2.dex */
public enum b0 {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* renamed from: id, reason: collision with root package name */
    private final int f35551id;

    b0(int i10) {
        this.f35551id = i10;
    }

    public static b0 determineFrom(String str) {
        if (str != null) {
            return APP_STORE;
        }
        return DEVELOPER;
    }

    public int getId() {
        return this.f35551id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f35551id);
    }
}
