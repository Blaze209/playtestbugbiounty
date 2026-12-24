package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteCustomFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase.CustomFunction f41206a;
    public final String name;
    public final int numArgs;

    public SQLiteCustomFunction(String str, int i10, SQLiteDatabase.CustomFunction customFunction) {
        if (str == null) {
            throw new IllegalArgumentException("name must not be null.");
        }
        this.name = str;
        this.numArgs = i10;
        this.f41206a = customFunction;
    }

    private void dispatchCallback(String[] strArr) {
        this.f41206a.a(strArr);
    }
}
