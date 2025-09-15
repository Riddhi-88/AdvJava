package collectiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :4:01:07 PM
* project :CoreJava
*/

 class Sample<T> {
	
	private T data;

	public Sample(T data) {
		this.data = data;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}
	

}
