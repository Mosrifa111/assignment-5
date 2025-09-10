### 6. Answer the following questions clearly:

1. What is the difference between **getElementById, getElementsByClassName, and querySelector / querySelectorAll**?
ans:getElementById("id") is a  single element (first one with that ID) ,getElementsByClassName("class") is an HTMLCollection (array-like, live collection) ,querySelector("selector") is
the first element that matches the CSS selector and querySelectorAll("selector") is a NodeList (array-like, static collection) of all matching elements
2. How do you **create and insert a new element into the DOM**?
ans: 
let newDiv = document.createElement("div");
newDiv.textContent = "Hello World!";
newDiv.className = "greeting";
document.body.appendChild(newDiv); // Adds at the end of body
let container = document.getElementById("container");
let firstChild = container.firstChild;
container.insertBefore(newDiv, firstChild);
3. What is **Event Bubbling** and how does it work?
ans: When an event occurs on an element, it bubbles up the DOM tree, triggering event listeners on its parent elements .
<div id="parent">
  <button id="child">Click Me</button>
</div>
<script>
document.getElementById("parent").addEventListener("click", () => {
  console.log("Parent clicked!");
});

document.getElementById("child").addEventListener("click", () => {
  console.log("Child clicked!");
});
</script>

4. What is **Event Delegation** in JavaScript? Why is it useful?
ans: Instead of attaching event listeners to each child element, you attach one listener to a parent element and detect the target using event.target.
it is used in this ways:
Saves memory (fewer listeners).

Handles dynamically added elements automatically.
5. What is the difference between **preventDefault() and stopPropagation()** methods?

ans:preventDefault():
Prevents the default browser behavior (like form submission, link navigation, context menu).
e.preventDefault().
and
stopPropagation():
Stops the event from bubbling up (or capturing down) the DOM tree.
e.stopPropagation().

